package riscv.instructions

import chisel3._
import chisel3.util._

// RISC-V R-type instruction format
object Instructions {
  // R-type instruction layout
  val OPCODE_R_TYPE = "b0110011".U(7.W)
  
  // funct3 values for R-type instructions
  val FUNCT3_ADD_SUB = "b000".U(3.W)
  val FUNCT3_SLL     = "b001".U(3.W)  // We'll use for OR
  val FUNCT3_SLT     = "b010".U(3.W)  // We'll use for AND
  val FUNCT3_XOR     = "b100".U(3.W)
  val FUNCT3_SRL_SRA = "b101".U(3.W)
  val FUNCT3_OR      = "b110".U(3.W)
  val FUNCT3_AND     = "b111".U(3.W)
  
  // funct7 values (for ADD/SUB distinction)
  val FUNCT7_ADD = "b0000000".U(7.W)
  val FUNCT7_SUB = "b0100000".U(7.W)
}

// Instruction bundle for R-type
class RTypeInstruction extends Bundle {
  val funct7 = UInt(7.W)  // bits 31-25
  val rs2    = UInt(5.W)  // bits 24-20
  val rs1    = UInt(5.W)  // bits 19-15
  val funct3 = UInt(3.W)  // bits 14-12
  val rd     = UInt(5.W)  // bits 11-7
  val opcode = UInt(7.W)  // bits 6-0
  
  // Helper method to create from raw 32-bit instruction
  def fromWord(inst: UInt): RTypeInstruction = {
    val wire = Wire(new RTypeInstruction)
    wire.funct7 := inst(31, 25)
    wire.rs2    := inst(24, 20)
    wire.rs1    := inst(19, 15)
    wire.funct3 := inst(14, 12)
    wire.rd     := inst(11, 7)
    wire.opcode := inst(6, 0)
    wire
  }
}