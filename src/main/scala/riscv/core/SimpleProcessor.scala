package riscv.core

import chisel3._
import chisel3.util._
import riscv.instructions._

class SimpleProcessor(width: Int = 32) extends Module {
  val io = IO(new Bundle {
    // Instruction input (from outside for now)
    val instruction = Input(UInt(32.W))
    
    // Register values input (from outside for now)
    val rs1Value = Input(UInt(width.W))
    val rs2Value = Input(UInt(width.W))
    
    // Results
    val result    = Output(UInt(width.W))
    val rd        = Output(UInt(5.W))
    val valid     = Output(Bool())
  })
  
  val decoder = Module(new Decoder(width))
  val execute = Module(new ExecuteStage(width))
  
  // Connect pipeline
  decoder.io.instruction := io.instruction
  execute.io.decoded := decoder.io.decoded
  execute.io.rs1Value := io.rs1Value
  execute.io.rs2Value := io.rs2Value
  
  // Outputs
  io.result := execute.io.result
  io.rd := execute.io.rd
  io.valid := execute.io.valid
  
  // Pipeline register (optional - for proper pipelining)
  // val decodeReg = RegNext(decoder.io.decoded)
  // execute.io.decoded := decodeReg
}