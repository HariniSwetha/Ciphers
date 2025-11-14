# Project Overview

This project is a Java implementation of the Permutation cipher. It's a command-line tool that encrypts and decrypts a message using a user-provided permutation key.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin PermutationCipher/PermutationCipher.java PermutationCipher/Main.java
```

**2. Run the program:**

```bash
java -cp bin PermutationCipher.Main
```

The program will then prompt you to enter a permutation key and a text.

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `PermutationCipher` package:
    *   `PermutationCipher`: Implements the core Permutation cipher algorithm.
    *   `Main`: Provides the command-line interface.
