# Project Overview

This project is a Java implementation of the SHA-256 hash function. It's a command-line tool that generates the SHA-256 hash of a user-provided text.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin SHA256/SHA256.java SHA256/Main.java
```

**2. Run the program:**

```bash
java -cp bin SHA256.Main
```

The program will then prompt you to enter a text to hash.

# Development Conventions

*   The code is written in Java and uses the `java.security.MessageDigest` class.
*   The code is organized into two classes in the `SHA256` package:
    *   `SHA256`: Implements the core logic of the SHA-256 hash function.
    *   `Main`: Provides the command-line interface to demonstrate SHA-256 hashing.
