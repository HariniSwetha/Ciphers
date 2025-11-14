# Project Overview

This project is a simplified Java implementation of the Enigma machine. It's a command-line tool that encrypts and decrypts a message using a single rotor and a reflector.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin EnigmaMachine/EnigmaMachine.java EnigmaMachine/Main.java
```

**2. Run the program:**

```bash
java -cp bin EnigmaMachine.Main
```

The program will then prompt you to enter an initial rotor position and a text.

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `EnigmaMachine` package:
    *   `EnigmaMachine`: Implements the core logic of a simplified Enigma machine.
    *   `Main`: Provides the command-line interface.
