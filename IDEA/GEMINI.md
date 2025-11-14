# Project Overview

This project is a Java implementation of the IDEA algorithm. It's a command-line tool that generates a random IDEA key, encrypts a message, and then decrypts it. This implementation uses the Bouncy Castle library.

# Building and Running

**1. Download the Bouncy Castle provider:**

```bash
wget https://repo1.maven.org/maven2/org/bouncycastle/bcprov-jdk15on/1.70/bcprov-jdk15on-1.70.jar
```

**2. Compile the Java files:**

```bash
mkdir bin
javac -cp bcprov-jdk15on-1.70.jar -d bin IDEA/IDEA.java IDEA/Main.java
```

**3. Run the program:**

```bash
java -cp bin:bcprov-jdk15on-1.70.jar IDEA.Main
```

The program will then prompt you to enter a text to encrypt.

# Development Conventions

*   The code is written in Java and uses the Bouncy Castle library.
*   The code is organized into two classes in the `IDEA` package:
    *   `IDEA`: Implements the core logic of IDEA encryption and decryption.
    *   `Main`: Provides the command-line interface to demonstrate IDEA encryption and decryption.
