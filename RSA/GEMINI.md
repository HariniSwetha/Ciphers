# Project Overview

This project is a Java implementation of the RSA algorithm. It's a command-line tool that generates an RSA key pair, encrypts a message, and then decrypts it.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin RSA/RSA.java RSA/Main.java
```

**2. Run the program:**

```bash
java -cp bin RSA.Main
```

The program will then prompt you to enter a bit length for the key and a message to encrypt (as a number).

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `RSA` package:
    *   `RSA`: Implements the core logic of the RSA algorithm.
    *   `Main`: Provides the command-line interface to demonstrate RSA encryption and decryption.
