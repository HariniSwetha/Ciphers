# Project Overview

This project is a Java implementation of the Diffie-Hellman key exchange protocol. It's a command-line tool that simulates the key exchange between two parties, Alice and Bob.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin DiffieHellman/DiffieHellman.java DiffieHellman/Main.java
```

**2. Run the program:**

```bash
java -cp bin DiffieHellman.Main
```

The program will then prompt you to enter a large prime number (p) and a generator (g).

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `DiffieHellman` package:
    *   `DiffieHellman`: Implements the core logic of the Diffie-Hellman key exchange.
    *   `Main`: Provides the command-line interface to simulate the key exchange.
