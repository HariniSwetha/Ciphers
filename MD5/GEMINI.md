# Project Overview

This project is a Java implementation of the MD5 hash function. It's a command-line tool that generates the MD5 hash of a user-provided text.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin MD5/MD5.java MD5/Main.java
```

**2. Run the program:**

```bash
java -cp bin MD5.Main
```

The program will then prompt you to enter a text to hash.

# Development Conventions

*   The code is written in Java and uses the `java.security.MessageDigest` class.
*   The code is organized into two classes in the `MD5` package:
    *   `MD5`: Implements the core logic of the MD5 hash function.
    *   `Main`: Provides the command-line interface to demonstrate MD5 hashing.
