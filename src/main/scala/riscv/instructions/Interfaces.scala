package riscv.instructions

import chisel3._
import chisel3.util._

// RISC-V-like instruction interface
class Instruction extends Bundle {
  val opcode = UInt(7.W)
  val rd = UInt(5.W)     // destination register
  val rs1 = UInt(5.W)    // source register 1
  val rs2 = UInt(5.W)    // source register 2
  val funct3 = UInt(3.W)
}

// Pipeline interface
class PipelineIO(width: Int) extends Bundle {
  val instruction = Input(new Instruction)
  val rs1Value = Input(UInt(width.W))
  val rs2Value = Input(UInt(width.W))
  val result = Output(UInt(width.W))
  val valid = Output(Bool())
}