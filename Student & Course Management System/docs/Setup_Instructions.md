# Setup Instructions

## JDK Version Used

This project is compiled and verified using **OpenJDK 21 (Eclipse Temurin 21.0.6 LTS)** on macOS.

```text
$ java -version
openjdk version "21.0.6" 2025-01-21 LTS
OpenJDK Runtime Environment Temurin-21.0.6+7 (build 21.0.6+7-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.6+7 (build 21.0.6+7-LTS, mixed mode, sharing)

$ javac -version
javac 21.0.6
```

## Installing and Configuring JDK

1. Install OpenJDK 21 (for example via Eclipse Temurin or Homebrew `openjdk@21`).
2. Ensure `JAVA_HOME` points to your JDK installation and `$JAVA_HOME/bin` is on your `PATH`:
   ```bash
   export JAVA_HOME=$(/usr/libexec/java_home -v 21)
   export PATH="$JAVA_HOME/bin:$PATH"
   ```
3. Verify the installation by running `java -version` and `javac -version`.

## Hello World Verification

To confirm the compiler and runtime work before building LearnTrack, a minimal `HelloWorld.java` file can be compiled and executed from the terminal:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, LearnTrack! JDK is ready.");
    }
}
```

Compile and run:

```bash
javac HelloWorld.java
java HelloWorld
```

Expected output:

```text
Hello, LearnTrack! JDK is ready.
```
