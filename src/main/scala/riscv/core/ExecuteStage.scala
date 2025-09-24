package riscv.core

import chisel3._
import chisel3.util._
import riscv.instructions._


class ExecuteStage(width: Int = 32) extends Module {
  val io = IO(new Bundle {
    // From Decoder
    val decoded = Input(new DecodedInstruction(width))
    
    // From Register File (simulated for now)
    val rs1Value = Input(UInt(width.W))
    val rs2Value = Input(UInt(width.W))
    
    // Outputs
    val result   = Output(UInt(width.W))
    val rd       = Output(UInt(5.W))
    val valid    = Output(Bool())
  })
  
  val alu = Module(new ALU(width))
  
  // Connect ALU
  alu.io.a := io.rs1Value
  alu.io.b := io.rs2Value
  alu.io.funct3 := io.decoded.funct3
  alu.io.funct7 := io.decoded.funct7
  
  // Outputs
  io.result := alu.io.result
  io.rd := io.decoded.rd
  io.valid := io.decoded.valid
  
  // Debug outputs (will be optimized away in synthesis)
  when(io.valid) {
  //  printf("EXECUTE: rs1=0x%x, rs2=0x%x, funct3=0x%x, result=0x%x, rd=%d\n",
  //    io.rs1Value, io.rs2Value, io.decoded.funct3, io.result, io.rd)
  }
}