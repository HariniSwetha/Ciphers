# Project Overview

This project is a Java implementation of the Hill cipher. It's a command-line tool that encrypts and decrypts a message using a user-provided 2x2 key matrix.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin HillCipher/HillCipher.java HillCipher/Main.java
```

**2. Run the program:**

```bash
java -cp bin HillCipher.Main
```

The program will then prompt you to enter a 2x2 key matrix and a text.

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `HillCipher` package:
    *   `HillCipher`: Implements the core Hill cipher algorithm for a 2x2 matrix.
    *   `Main`: Provides the command-line interface.
