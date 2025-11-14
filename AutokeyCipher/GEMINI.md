# Project Overview

This project is a Java implementation of the Autokey cipher. It's a command-line tool that encrypts and decrypts a message using a user-provided key.

# Building and Running

**1. Compile the Java files:**

```bash
mkdir bin
javac -d bin AutokeyCipher/AutokeyCipher.java AutokeyCipher/Main.java
```

**2. Run the program:**

```bash
java -cp bin AutokeyCipher.Main
```

The program will then prompt you to enter a key and a text.

# Development Conventions

*   The code is written in Java.
*   The code is organized into two classes in the `AutokeyCipher` package:
    *   `AutokeyCipher`: Implements the core Autokey cipher algorithm.
    *   `Main`: Provides the command-line interface.
