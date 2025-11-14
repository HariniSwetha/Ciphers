package RSA;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the bit length for the RSA key: ");
        int bitLength = scanner.nextInt();
        scanner.nextLine(); // consume the newline

        RSA rsa = new RSA(bitLength);

        System.out.print("Enter the message to encrypt (as a number): ");
        BigInteger message = new BigInteger(scanner.nextLine());

        BigInteger encryptedMessage = rsa.encrypt(message);
        System.out.println("Encrypted message: " + encryptedMessage);

        BigInteger decryptedMessage = rsa.decrypt(encryptedMessage);
        System.out.println("Decrypted message: " + decryptedMessage);

        scanner.close();
    }
}
