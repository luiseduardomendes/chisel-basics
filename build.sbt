// ThisBuild config should be at the top
ThisBuild / version := "0.1.0"
ThisBuild / scalaVersion := "2.13.12"

// Chisel version defined as a val
val chiselVersion = "6.2.0"

lazy val root = (project in file("."))
  .settings(
    name := "chisel-alu",
    
    // Library dependencies - note the commas!
    libraryDependencies ++= Seq(
      "org.chipsalliance" %% "chisel" % chiselVersion,
      "edu.berkeley.cs" %% "chiseltest" % "6.0.0" % "test"
    ),
    
    // Compiler options
    scalacOptions ++= Seq(
      "-language:reflectiveCalls",
      "-deprecation",
      "-feature",
      "-Xcheckinit",
      "-Ymacro-annotations"
    ),
    
    // Chisel compiler plugin
    addCompilerPlugin("org.chipsalliance" % "chisel-plugin" % chiselVersion cross CrossVersion.full)
  )