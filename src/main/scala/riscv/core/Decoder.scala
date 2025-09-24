package riscv.core

import chisel3._
import chisel3.util._
import riscv.instructions._


// Decoded instruction information
class DecodedInstruction(width: Int = 32) extends Bundle {
  val valid     = Bool()
  val opcode    = UInt(7.W)
  val rd        = UInt(5.W)
  val rs1       = UInt(5.W)
  val rs2       = UInt(5.W)
  val funct3    = UInt(3.W)
  val funct7    = UInt(7.W)
  val aluOp     = UInt(3.W)  // Simplified ALU operation code
}

class Decoder(width: Int = 32) extends Module {
  val io = IO(new Bundle {
    val instruction = Input(UInt(32.W))
    val decoded     = Output(new DecodedInstruction(width))
  })
  
  // Default outputs
  io.decoded.valid := false.B
  io.decoded.opcode := 0.U
  io.decoded.rd := 0.U
  io.decoded.rs1 := 0.U
  io.decoded.rs2 := 0.U
  io.decoded.funct3 := 0.U
  io.decoded.funct7 := 0.U
  io.decoded.aluOp := 0.U
  
  // Parse instruction fields
  val inst = io.instruction
  val opcode = inst(6, 0)
  val rd = inst(11, 7)
  val funct3 = inst(14, 12)
  val rs1 = inst(19, 15)
  val rs2 = inst(24, 20)
  val funct7 = inst(31, 25)
  
  // Check if it's a supported R-type instruction
  when(opcode === Instructions.OPCODE_R_TYPE) {
    io.decoded.valid := true.B
    io.decoded.opcode := opcode
    io.decoded.rd := rd
    io.decoded.rs1 := rs1
    io.decoded.rs2 := rs2
    io.decoded.funct3 := funct3
    io.decoded.funct7 := funct7
    
    // Map to simplified ALU operation
    switch(funct3) {
      is(Instructions.FUNCT3_ADD_SUB) {
        when(funct7 === Instructions.FUNCT7_ADD) {
          io.decoded.aluOp := 0.U  // ADD
        }.elsewhen(funct7 === Instructions.FUNCT7_SUB) {
          io.decoded.aluOp := 1.U  // SUB
        }
      }
      is(Instructions.FUNCT3_OR)  { io.decoded.aluOp := 2.U }  // OR
      is(Instructions.FUNCT3_AND) { io.decoded.aluOp := 3.U }  // AND
      is(Instructions.FUNCT3_XOR) { io.decoded.aluOp := 4.U }  // XOR
    }
  }
}