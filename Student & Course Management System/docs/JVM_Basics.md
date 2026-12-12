# JVM Basics

## What are JDK, JRE, and JVM?

- **JVM (Java Virtual Machine):** The runtime engine that executes Java bytecode. It translates bytecode into machine instructions for the host operating system and handles memory management (like garbage collection).
- **JRE (Java Runtime Environment):** The environment needed to *run* compiled Java programs. It bundles the JVM together with the core Java class libraries (`java.lang`, `java.util`, etc.).
- **JDK (Java Development Kit):** The full toolkit needed to *develop* Java programs. It includes the JRE (and therefore the JVM) plus developer tools such as `javac` (the compiler), `jar`, and `javadoc`.

In short: **JDK = JRE + Development Tools**, and **JRE = JVM + Standard Libraries**.

## What is Bytecode?

When you compile a `.java` source file with `javac`, it is not turned directly into CPU-specific machine code (like an `.exe` or macOS Mach-O binary). Instead, `javac` produces `.class` files containing **bytecode**—a compact, platform-neutral intermediate instruction set designed specifically for the JVM.

## What Does "Write Once, Run Anywhere" Mean?

Because `javac` compiles Java source code into standard bytecode rather than OS-specific machine code, the exact same `.class` files can run unmodified on Windows, macOS, or Linux. Each operating system only needs its own JVM implementation to interpret or JIT-compile that bytecode into native instructions at runtime.

This separation between the compiler output (bytecode) and the host platform (JVM) is what makes Java portable—you write and compile your code once, and any system with a compatible JVM can run it.
