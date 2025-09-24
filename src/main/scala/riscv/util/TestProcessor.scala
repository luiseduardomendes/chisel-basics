package riscv.util

import circt.stage.ChiselStage

import riscv.core.SimpleProcessor

object TestProcessor extends App {
  println("=== GENERATING SIMPLE PROCESSOR VERILOG ===")
  
  val verilog = ChiselStage.emitSystemVerilog(
    new SimpleProcessor(32),
    firtoolOpts = Array("--disable-all-randomization", "--strip-debug-info")
  )
  
  println("=== GENERATED VERILOG ===")
  println(verilog)
  println("=== END VERILOG ===")
  
  // Save to file
  import java.nio.file.{Files, Paths}
  Files.write(Paths.get("generated/SimpleProcessor.v"), verilog.getBytes)

  println("Verilog saved to generated/SimpleProcessor.v")
}