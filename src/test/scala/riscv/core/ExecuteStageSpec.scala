package riscv.core

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

class ExecuteStageSpec extends AnyFlatSpec with ChiselScalatestTester {
  
  "ExecuteStage" should "execute ADD instruction" in {
    test(new ExecuteStage(32)) { dut =>
      // Set up ADD instruction: funct3=000, funct7=0000000
      dut.io.decoded.valid.poke(true.B)
      dut.io.decoded.funct3.poke("b000".U)
      dut.io.decoded.funct7.poke("b0000000".U)
      dut.io.decoded.rd.poke(1.U)
      
      dut.io.rs1Value.poke(10.U)
      dut.io.rs2Value.poke(5.U)
      
      dut.io.valid.expect(true.B)
      dut.io.result.expect(15.U)  // 10 + 5
      dut.io.rd.expect(1.U)
    }
  }

  it should "execute SUB instruction" in {
    test(new ExecuteStage(32)) { dut =>
      // SUB: funct3=000, funct7=0100000
      dut.io.decoded.valid.poke(true.B)
      dut.io.decoded.funct3.poke("b000".U)
      dut.io.decoded.funct7.poke("b0100000".U)
      dut.io.decoded.rd.poke(1.U)
      
      dut.io.rs1Value.poke(10.U)
      dut.io.rs2Value.poke(5.U)
      
      dut.io.valid.expect(true.B)
      dut.io.result.expect(5.U)  // 10 - 5
      dut.io.rd.expect(1.U)
    }
  }

  it should "execute OR instruction" in {
    test(new ExecuteStage(32)) { dut =>
      // OR: funct3=110
      dut.io.decoded.valid.poke(true.B)
      dut.io.decoded.funct3.poke("b110".U)
      dut.io.decoded.funct7.poke(0.U)  // Don't care for OR
      dut.io.decoded.rd.poke(1.U)
      
      dut.io.rs1Value.poke(0xF0.U)
      dut.io.rs2Value.poke(0x0F.U)
      
      dut.io.valid.expect(true.B)
      dut.io.result.expect(0xFF.U)  // 0xF0 | 0x0F
      dut.io.rd.expect(1.U)
    }
  }

  it should "execute AND instruction" in {
    test(new ExecuteStage(32)) { dut =>
      // AND: funct3=111
      dut.io.decoded.valid.poke(true.B)
      dut.io.decoded.funct3.poke("b111".U)
      dut.io.decoded.funct7.poke(0.U)  // Don't care for AND
      dut.io.decoded.rd.poke(1.U)
      
      dut.io.rs1Value.poke(0xFF.U)
      dut.io.rs2Value.poke(0xF0.U)
      
      dut.io.valid.expect(true.B)
      dut.io.result.expect(0xF0.U)  // 0xFF & 0xF0
      dut.io.rd.expect(1.U)
    }
  }

  it should "execute XOR instruction" in {
    test(new ExecuteStage(32)) { dut =>
      // XOR: funct3=100
      dut.io.decoded.valid.poke(true.B)
      dut.io.decoded.funct3.poke("b100".U)
      dut.io.decoded.funct7.poke(0.U)  // Don't care for XOR
      dut.io.decoded.rd.poke(1.U)
      
      dut.io.rs1Value.poke(0xAA.U)
      dut.io.rs2Value.poke(0x55.U)
      
      dut.io.valid.expect(true.B)
      dut.io.result.expect(0xFF.U)  // 0xAA ^ 0x55
      dut.io.rd.expect(1.U)
    }
  }

  it should "handle invalid funct3 values" in {
    test(new ExecuteStage(32)) { dut =>
      // Unknown funct3 should default to 0
      dut.io.decoded.valid.poke(true.B)
      dut.io.decoded.funct3.poke("b101".U)  // Some unsupported value
      dut.io.decoded.funct7.poke(0.U)
      dut.io.decoded.rd.poke(1.U)
      
      dut.io.rs1Value.poke(10.U)
      dut.io.rs2Value.poke(5.U)
      
      dut.io.valid.expect(true.B)
      dut.io.result.expect(0.U)  // Default case in ALU
      dut.io.rd.expect(1.U)
    }
  }
}