# RISC-V Processor in Chisel

A beginner-friendly Chisel implementation of a RISC-V processor core, designed for hardware engineers learning Chisel and digital design.

## 🎯 Project Overview

This repository contains a Chisel-based implementation of a RISC-V processor featuring:
- **R-type instruction support** (ADD, SUB, OR, AND, XOR)
- **Modular pipeline stages** (Decode + Execute)
- **Comprehensive testbenches** with ChiselTest
- **Verilog generation** for FPGA/ASIC flow

## 📁 Project Structure

```
chisel-basics/
├── src/main/scala/riscv/
│   ├── core/                 # Main processor components
│   │   ├── ALU.scala         # Arithmetic Logic Unit
│   │   ├── Decoder.scala     # Instruction decoder
│   │   ├── ExecuteStage.scala# Execute pipeline stage
│   │   └── SimpleProcessor.scala # Top-level processor
│   ├── instructions/         # Instruction definitions
│   │   ├── Instructions.scala# RISC-V instruction formats
│   │   └── Interfaces.scala  # Hardware interfaces
│   └── util/
│       └── GenerateVerilog.scala # Verilog generation utility
├── src/test/scala/riscv/     # Comprehensive test suites
└── generated/                # Generated Verilog files
```

## 🚀 Quick Start

### Prerequisites
- Java JDK 8-21
- sbt (Scala Build Tool)
- Ubuntu/Linux (recommended)

### Installation
```bash
# Clone repository
git clone <repository-url>
cd chisel-basics

# Install Scala tools
curl -fL https://github.com/coursier/launchers/raw/master/cs-x86_64-pc-linux.gz | gzip -d > cs
chmod +x cs
sudo mv cs /usr/local/bin/
cs setup
```

### Basic Commands
```bash
# Compile project
sbt compile

# Run all tests
sbt test

# Generate Verilog
sbt "runMain riscv.util.GenerateVerilog"

# Run specific test suite
sbt "testOnly riscv.core.ALUSpec"
```

## 🏗️ Hardware Components

### ALU (Arithmetic Logic Unit)
- Supports RISC-V R-type operations
- 32-bit data path
- Combinational logic design

### Instruction Decoder
- Parses RISC-V instruction formats
- Validates supported operations
- Extracts register indices and immediates

### Execute Stage
- Connects decoder to ALU
- Maintains pipeline state
- Handles result forwarding

## 🧪 Testing

The project includes comprehensive testbenches:

```bash
# Unit tests
sbt "testOnly riscv.core.ALUSpec"           # ALU operations
sbt "testOnly riscv.core.DecoderSpec"       # Instruction decoding
sbt "testOnly riscv.core.ExecuteStageSpec"  # Pipeline execution

# Integration test
sbt "testOnly riscv.core.SimpleProcessorSpec" # Full processor
```

## 🔧 Verilog Generation

Generate synthesizable Verilog for your target platform:

```bash
# Generate all components
sbt "runMain riscv.util.GenerateVerilog"

# Output files in generated/ directory
ls generated/
```

## 📚 Learning Path

### For Chisel Beginners
1. Start with `ALU.scala` - basic combinational logic
2. Study `Decoder.scala` - instruction parsing
3. Examine testbenches in `src/test/scala/`
4. Generate and examine Verilog output

### For RISC-V Implementation
1. Review R-type instruction format in `Instructions.scala`
2. Understand pipeline flow in `SimpleProcessor.scala`
3. Extend with I-type, load/store instructions
4. Add register file and memory stages

## 🎓 Key Chisel Concepts Demonstrated

- **Module System**: Hardware component abstraction
- **Bundle Types**: Structured interfaces
- **Type Safety**: Compile-time hardware validation
- **Functional Programming**: Hardware as composable functions
- **Test-Driven Development**: ChiselTest integration

## 🔄 Typical Workflow

```bash
# 1. Make changes to Chisel code
vim src/main/scala/riscv/core/ALU.scala

# 2. Run tests continuously
sbt ~test

# 3. Generate Verilog after tests pass
sbt "runMain riscv.util.GenerateVerilog"

# 4. Verify generated hardware
cat generated/ALU.v
```

## 🚧 Project Status

**Current Features:**
- ✅ R-type instruction support
- ✅ Modular pipeline design
- ✅ Comprehensive test coverage
- ✅ Verilog generation
- ✅ Clean package organization

**Planned Enhancements:**
- 🔄 I-type instruction support
- 🔄 Register file implementation
- 🔄 Memory access unit
- 🔄 Five-stage pipeline
- 🔄 Cache system

## 🤝 Contributing

This is a learning project! Feel free to:
- Experiment with new instructions
- Add additional pipeline stages
- Implement different microarchitectures
- Improve test coverage
- Enhance documentation

## 📖 Learning Resources

- [Chisel Documentation](https://www.chisel-lang.org/)
- [RISC-V Specification](https://riscv.org/technical/specifications/)
- [Scala Language Tour](https://docs.scala-lang.org/tour/tour-of-scala.html)
- [sbt Reference Manual](https://www.scala-sbt.org/1.x/docs/)

## 🙏 Acknowledgments

Designed for hardware engineers transitioning from Verilog/VHDL to modern hardware construction languages. Perfect for learning Chisel concepts while building practical RISC-V implementations.

