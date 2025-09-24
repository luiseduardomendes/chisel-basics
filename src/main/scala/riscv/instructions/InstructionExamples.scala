package riscv.core

object InstructionExamples {
  // R-type instruction encoding helpers
  def ADD(rd: Int, rs1: Int, rs2: Int): Int = {
    require(rd >= 0 && rd < 32, "rd must be 0-31")
    require(rs1 >= 0 && rs1 < 32, "rs1 must be 0-31")
    require(rs2 >= 0 && rs2 < 32, "rs2 must be 0-31")
    (0x00000000 | (rs2 << 20) | (rs1 << 15) | (0 << 12) | (rd << 7) | 0x33)
  }
  
  def SUB(rd: Int, rs1: Int, rs2: Int): Int = {
    (0x40000000 | (rs2 << 20) | (rs1 << 15) | (0 << 12) | (rd << 7) | 0x33)
  }
  
  def OR(rd: Int, rs1: Int, rs2: Int): Int = {
    (0x00000000 | (rs2 << 20) | (rs1 << 15) | (6 << 12) | (rd << 7) | 0x33)
  }
  
  def AND(rd: Int, rs1: Int, rs2: Int): Int = {
    (0x00000000 | (rs2 << 20) | (rs1 << 15) | (7 << 12) | (rd << 7) | 0x33)
  }
  
  def XOR(rd: Int, rs1: Int, rs2: Int): Int = {
    (0x00000000 | (rs2 << 20) | (rs1 << 15) | (4 << 12) | (rd << 7) | 0x33)
  }
}