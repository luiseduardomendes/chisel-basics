package riscv.core

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

class ALUSpec extends AnyFlatSpec with ChiselScalatestTester {
  "ALU" should "perform ADD operation" in {
    test(new ALU(32)) { dut =>
      dut.io.a.poke(5.U)
      dut.io.b.poke(3.U)
      dut.io.funct3.poke("b000".U)  // ADD/SUB
      dut.io.funct7.poke("b0000000".U)  // ADD
      dut.io.result.expect(8.U)
    }
  }

  it should "perform SUB operation" in {
    test(new ALU(32)) { dut =>
      dut.io.a.poke(10.U)
      dut.io.b.poke(4.U)
      dut.io.funct3.poke("b000".U)  // ADD/SUB
      dut.io.funct7.poke("b0100000".U)  // SUB
      dut.io.result.expect(6.U)
    }
  }

  it should "perform OR operation" in {
    test(new ALU(32)) { dut =>
      dut.io.a.poke(5.U)    // 101
      dut.io.b.poke(3.U)    // 011
      dut.io.funct3.poke("b110".U)  // OR
      dut.io.funct7.poke(0.U)  // Don't care for OR
      dut.io.result.expect(7.U)  // 111
    }
  }

  it should "perform AND operation" in {
    test(new ALU(32)) { dut =>
      dut.io.a.poke(5.U)    // 101
      dut.io.b.poke(3.U)    // 011
      dut.io.funct3.poke("b111".U)  // AND
      dut.io.funct7.poke(0.U)  // Don't care for AND
      dut.io.result.expect(1.U)  // 001
    }
  }

  it should "perform XOR operation" in {
    test(new ALU(32)) { dut =>
      dut.io.a.poke(5.U)    // 101
      dut.io.b.poke(3.U)    // 011
      dut.io.funct3.poke("b100".U)  // XOR
      dut.io.funct7.poke(0.U)  // Don't care for XOR
      dut.io.result.expect(6.U)  // 110
    }
  }

  it should "handle maximum integer values" in {
    test(new ALU(32)) { dut =>
      val maxUint = (Math.pow(2, 32) - 1).toLong.U
      dut.io.a.poke(maxUint)
      dut.io.b.poke(0.U)
      dut.io.funct3.poke("b000".U)  // ADD
      dut.io.funct7.poke("b0000000".U)
      dut.io.result.expect(maxUint)
    }
  }

  it should "handle edge cases for subtraction" in {
    test(new ALU(32)) { dut =>
      dut.io.a.poke(0.U)
      dut.io.b.poke(1.U)
      dut.io.funct3.poke("b000".U)  // SUB
      dut.io.funct7.poke("b0100000".U)
      dut.io.result.expect("hffffffff".U)  // -1 in two's complement
    }
  }
}