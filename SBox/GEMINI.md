# Project Overview

This project is a Java implementation of a simple Substitution Box (S-Box). It's a command-line tool that demonstrates how an S-Box can be used to substitute a 4-bit value.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin SBox/SBox.java SBox/Main.java
```

**2. Run the program:**

```bash
java -cp bin SBox.Main
```

The program will then prompt you to enter a 4-bit value (0-15) to substitute.

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `SBox` package:
    *   `SBox`: Implements a simple S-Box.
    *   `Main`: Provides the command-line interface to demonstrate S-Box substitution.
