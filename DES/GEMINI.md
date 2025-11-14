# Project Overview

This project is a Java implementation of the DES algorithm. It's a command-line tool that generates a random DES key, encrypts a message, and then decrypts it.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin DES/DES.java DES/Main.java
```

**2. Run the program:**

```bash
java -cp bin DES.Main
```

The program will then prompt you to enter a text to encrypt.

# Development Conventions

*   The code is written in Java and uses the Java Cryptography Architecture (JCA).
*   The code is organized into two classes in the `DES` package:
    *   `DES`: Implements the core logic of DES encryption and decryption.
    *   `Main`: Provides the command-line interface to demonstrate DES encryption and decryption.
