# Project Overview

This project is a Java implementation of the Caesar cipher. It's a command-line tool that encrypts and decrypts a message using a user-provided shift value.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin CaesarCipher/CaesarCipher.java CaesarCipher/Main.java
```

**2. Run the program:**

```bash
java -cp bin CaesarCipher.Main
```

The program will then prompt you to enter a text and a shift value.

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `CaesarCipher` package:
    *   `CaesarCipher`: Implements the core Caesar cipher algorithm.
    *   `Main`: Provides the command-line interface.