package DiffieHellman;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a large prime number (p): ");
        BigInteger p = new BigInteger(scanner.nextLine());

        System.out.print("Enter a generator (g): ");
        BigInteger g = new BigInteger(scanner.nextLine());

        // Alice
        DiffieHellman alice = new DiffieHellman(p, g);
        BigInteger alicePublicKey = alice.getPublicKey();
        System.out.println("Alice's public key: " + alicePublicKey);

        // Bob
        DiffieHellman bob = new DiffieHellman(p, g);
        BigInteger bobPublicKey = bob.getPublicKey();
        System.out.println("Bob's public key: " + bobPublicKey);

        // Exchange public keys and generate shared secrets
        alice.generateSharedSecret(bobPublicKey, p);
        bob.generateSharedSecret(alicePublicKey, p);

        System.out.println("Alice's shared secret: " + alice.getSharedSecret());
        System.out.println("Bob's shared secret: " + bob.getSharedSecret());

        if (alice.getSharedSecret().equals(bob.getSharedSecret())) {
            System.out.println("Shared secrets match!");
        } else {
            System.out.println("Shared secrets do not match!");
        }

        scanner.close();
    }
}
