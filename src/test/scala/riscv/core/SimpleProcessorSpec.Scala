package riscv.core

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec
import riscv.instructions.InstructionExamples
import scala.util.Random

class SimpleProcessorSpec extends AnyFlatSpec with ChiselScalatestTester {
  "SimpleProcessor" should "process ADD instruction end-to-end" in {
    test(new SimpleProcessor(32)) { dut =>
      // ADD x1, x2, x3 with values x2=10, x3=5
      dut.io.instruction.poke(ADD(1, 2, 3).U)
      dut.io.rs1Value.poke(10.U)  // x2 value
      dut.io.rs2Value.poke(5.U)   // x3 value
      
      dut.io.valid.expect(true.B)
      dut.io.result.expect(15.U)  // 10 + 5
      dut.io.rd.expect(1.U)       // Destination register x1
    }
  }

  it should "process all R-type instructions" in {
    test(new SimpleProcessor(32)) { dut =>
      val instructions = Seq(
        (ADD(1, 2, 3), 10, 5, 15),   // ADD: 10 + 5 = 15
        (SUB(1, 2, 3), 10, 5, 5),    // SUB: 10 - 5 = 5
        (OR(1, 2, 3), 0xF0, 0x0F, 0xFF),  // OR
        (AND(1, 2, 3), 0xFF, 0xF0, 0xF0)  // AND
      )

      instructions.foreach { case (inst, rs1Val, rs2Val, expected) =>
        dut.io.instruction.poke(inst.U)
        dut.io.rs1Value.poke(rs1Val.U)
        dut.io.rs2Value.poke(rs2Val.U)
        
        dut.io.valid.expect(true.B)
        dut.io.result.expect(expected.U)
      }
    }
  }

  it should "reject non-R-type instructions" in {
    test(new SimpleProcessor(32)) { dut =>
      // ADDI instruction (I-type, not R-type)
      dut.io.instruction.poke("h00208193".U)  // ADDI x3, x1, 2
      dut.io.rs1Value.poke(10.U)
      dut.io.rs2Value.poke(5.U)
      
      dut.io.valid.expect(false.B)  // Should be invalid
    }
  }

  it should "handle random test cases" in {
    test(new SimpleProcessor(32)) { dut =>
      val rand = new Random(42)  // Fixed seed for reproducibility
      
      for (i <- 0 until 50) {
        val a = rand.nextInt(1000)
        val b = rand.nextInt(1000)
        val rd = rand.nextInt(31) + 1  // Avoid x0
        val rs1 = rand.nextInt(31) + 1
        val rs2 = rand.nextInt(31) + 1
        
        // Test ADD
        dut.io.instruction.poke(ADD(rd, rs1, rs2).U)
        dut.io.rs1Value.poke(a.U)
        dut.io.rs2Value.poke(b.U)
        
        dut.io.valid.expect(true.B)
        dut.io.result.expect((a + b).U)
        dut.io.rd.expect(rd.U)
      }
    }
  }

  it should "handle register x0 as source" in {
    test(new SimpleProcessor(32)) { dut =>
      // ADD x1, x0, x2 where x0 is always 0
      dut.io.instruction.poke(ADD(1, 0, 2).U)
      dut.io.rs1Value.poke(999.U)  // x0 should be 0, but we simulate x0=0
      dut.io.rs2Value.poke(5.U)    // x2 value
      
      dut.io.valid.expect(true.B)
      dut.io.result.expect(5.U)  // 0 + 5 = 5
    }
  }
}