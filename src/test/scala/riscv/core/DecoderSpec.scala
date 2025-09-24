package riscv.core

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec
import riscv.instructions.InstructionExamples

class DecoderSpec extends AnyFlatSpec with ChiselScalatestTester {
  "Decoder" should "decode ADD instruction correctly" in {
    test(new Decoder(32)) { dut =>
      // ADD x1, x2, x3
      dut.io.instruction.poke(ADD(1, 2, 3).U)
      
      dut.io.decoded.valid.expect(true.B)
      dut.io.decoded.opcode.expect("b0110011".U)
      dut.io.decoded.rd.expect(1.U)
      dut.io.decoded.rs1.expect(2.U)
      dut.io.decoded.rs2.expect(3.U)
      dut.io.decoded.funct3.expect("b000".U)
      dut.io.decoded.funct7.expect("b0000000".U)
      dut.io.decoded.aluOp.expect(0.U)  // ADD
    }
  }

  it should "decode SUB instruction correctly" in {
    test(new Decoder(32)) { dut =>
      // SUB x1, x2, x3
      dut.io.instruction.poke(SUB(1, 2, 3).U)
      
      dut.io.decoded.valid.expect(true.B)
      dut.io.decoded.funct3.expect("b000".U)
      dut.io.decoded.funct7.expect("b0100000".U)
      dut.io.decoded.aluOp.expect(1.U)  // SUB
    }
  }

  it should "decode OR instruction correctly" in {
    test(new Decoder(32)) { dut =>
      // OR x1, x2, x3
      dut.io.instruction.poke(OR(1, 2, 3).U)
      
      dut.io.decoded.valid.expect(true.B)
      dut.io.decoded.funct3.expect("b110".U)
      dut.io.decoded.aluOp.expect(2.U)  // OR
    }
  }

  it should "decode AND instruction correctly" in {
    test(new Decoder(32)) { dut =>
      // AND x1, x2, x3
      dut.io.instruction.poke(AND(1, 2, 3).U)
      
      dut.io.decoded.valid.expect(true.B)
      dut.io.decoded.funct3.expect("b111".U)
      dut.io.decoded.aluOp.expect(3.U)  // AND
    }
  }

  it should "reject non-R-type instructions" in {
    test(new Decoder(32)) { dut =>
      // Some non-R-type opcode
      dut.io.instruction.poke("h00000013".U)  // ADDI (I-type)
      dut.io.decoded.valid.expect(false.B)
    }
  }

  it should "handle invalid funct3 values gracefully" in {
    test(new Decoder(32)) { dut =>
      // R-type with invalid funct3
      val invalidInst = (0x00000000 | (3 << 20) | (2 << 15) | (5 << 12) | (1 << 7) | 0x33).U
      dut.io.instruction.poke(invalidInst)
      
      dut.io.decoded.valid.expect(true.B)  // Still valid R-type
      dut.io.decoded.aluOp.expect(0.U)     // But aluOp defaults
    }
  }
}