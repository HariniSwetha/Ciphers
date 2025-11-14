# Project Overview

This project is a Java implementation of the Blowfish cipher. It's a command-line tool that encrypts and decrypts a message using a user-provided key. The implementation includes the core Blowfish algorithm and the Electronic Codebook (ECB) mode of operation.

# Building and Running

**1. Compile the Java files:**

```bash
javac BlowfishCipher/blowfish.java BlowfishCipher/blowfishModes.java BlowfishCipher/Main.java
```

**2. Run the program:**

```bash
java -cp . Main
```

The program will then wait for you to enter a key and a message on separate lines.

**TODO:** Add a more user-friendly command-line interface.

# Development Conventions

*   The code is written in Java.
*   The code is organized into three classes:
    *   `blowfish`: Implements the core Blowfish algorithm.
    *   `blowfishModes`: Implements the ECB mode of operation.
    *   `Main`: Provides the command-line interface.
*   The code is not currently under version control.
*   There are no automated tests.
