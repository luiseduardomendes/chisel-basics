package object riscv {
  import chisel3._
  
  // Common type aliases and constants
  type Word = UInt
  type Addr = UInt
  type RegAddr = UInt
  
  val XLEN = 32
  val REG_COUNT = 32
}