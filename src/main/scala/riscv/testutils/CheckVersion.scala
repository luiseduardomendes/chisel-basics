package riscv.testutils

object CheckVersion extends App {
  try {
    val chiselVersion = Class.forName("chisel3.BuildInfo")
    val versionMethod = chiselVersion.getMethod("version")
    println(s"Chisel version: ${versionMethod.invoke(null)}")
  } catch {
    case e: Exception => 
      println(s"Error checking version: $e")
      println("Trying alternative method...")
      
      // Alternative check
      try {
        val packageInfo = Class.forName("chisel3.package$")
        println("Chisel 3.x detected")
      } catch {
        case e: Exception => 
          println("Cannot determine Chisel version")
      }
  }
}