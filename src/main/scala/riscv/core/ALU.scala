package riscv.core

import chisel3._
import chisel3.util._
import riscv.instructions._

class ALU(width: Int = 32) extends Module {
  val io = IO(new Bundle {
    val a        = Input(UInt(width.W))
    val b        = Input(UInt(width.W))
    val funct3   = Input(UInt(3.W))    // R-type funct3 field
    val funct7   = Input(UInt(7.W))    // R-type funct7 field (for ADD/SUB)
    val result   = Output(UInt(width.W))
  })
  
  // Internal signals for operations
  val addResult = io.a + io.b
  val subResult = io.a - io.b
  val orResult  = io.a | io.b
  val andResult = io.a & io.b
  val xorResult = io.a ^ io.b
  
  // Default result
  io.result := 0.U
  
  // Decode operation based on funct3 and funct7
  switch(io.funct3) {
    is(Instructions.FUNCT3_ADD_SUB) {
      // ADD vs SUB determined by funct7
      when(io.funct7 === Instructions.FUNCT7_ADD) {
        io.result := addResult
      }.elsewhen(io.funct7 === Instructions.FUNCT7_SUB) {
        io.result := subResult
      }.otherwise {
        io.result := 0.U  // Invalid, default to 0
      }
    }
    
    is(Instructions.FUNCT3_OR) {
      io.result := orResult
    }
    
    is(Instructions.FUNCT3_AND) {
      io.result := andResult
    }
    
    is(Instructions.FUNCT3_XOR) {
      io.result := xorResult
    }
    
    // Default case for unsupported operations
    is("b001".U) { io.result := orResult }  // Map SLL to OR for now
    is("b010".U) { io.result := andResult } // Map SLT to AND for now
  }
}