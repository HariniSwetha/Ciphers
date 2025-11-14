# Project Overview

This project is a Java implementation of the Vigenere cipher. It's a command-line tool that encrypts and decrypts a message using a user-provided key.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin VigenereCipher/VigenereCipher.java VigenereCipher/Main.java
```

**2. Run the program:**

```bash
java -cp bin VigenereCipher.Main
```

The program will then prompt you to enter a text and a key.

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `VigenereCipher` package:
    *   `VigenereCipher`: Implements the core Vigenere cipher algorithm.
    *   `Main`: Provides the command-line interface.
