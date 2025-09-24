package riscv.util

// For Chisel 6.x, use this import:
import circt.stage.ChiselStage

import riscv.core.ALU
import riscv.core.SimpleProcessor

object GenerateVerilog extends App {
  println("Generating ALU Verilog...")
  
  // Generate the Verilog
  val verilog = ChiselStage.emitSystemVerilog(
    new ALU,
    firtoolOpts = Array("--disable-all-randomization", "--strip-debug-info")
  )
  
  println("=== GENERATED VERILOG ===")
  println(verilog)
  println("=== END VERILOG ===")
  
  // Save to file
  import java.nio.file.{Files, Paths}
  Files.write(Paths.get("generated/ALU.v"), verilog.getBytes)

  println("Verilog saved to generated/ALU.v")
}