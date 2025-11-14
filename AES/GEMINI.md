# Project Overview

This project is a Java implementation of the AES algorithm. It's a command-line tool that generates a random AES key, encrypts a message, and then decrypts it.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin AES/AES.java AES/Main.java
```

**2. Run the program:**

```bash
java -cp bin AES.Main
```

The program will then prompt you to enter a text to encrypt.

# Development Conventions

*   The code is written in Java and uses the Java Cryptography Architecture (JCA).
*   The code is organized into two classes in the `AES` package:
    *   `AES`: Implements the core logic of AES encryption and decryption.
    *   `Main`: Provides the command-line interface to demonstrate AES encryption and decryption.
