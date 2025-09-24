package riscv

object Main extends App {
  args match {
    case Array("generate") => 
      println("Generating Verilog...")
      // Directly call the method instead of trying to import
      import riscv.util.GenerateVerilog
      GenerateVerilog.main(Array())
      
    case Array("version") => 
      println("Checking version...")
      import riscv.testutils.CheckVersion
      CheckVersion.main(Array())
      
    case _ => 
      println("Usage: sbt 'runMain riscv.Main <command>'")
      println("Commands:")
      println("  generate - Generate Verilog for the processor")
      println("  version  - Check Chisel version")
  }
}