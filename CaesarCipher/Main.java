package CaesarCipher;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text to encrypt: ");
        String plainText = scanner.nextLine();

        System.out.print("Enter the shift value: ");
        int shift = scanner.nextInt();

        String cipherText = CaesarCipher.encrypt(plainText, shift);
        System.out.println("Encrypted text: " + cipherText);

        String decryptedText = CaesarCipher.decrypt(cipherText, shift);
        System.out.println("Decrypted text: " + decryptedText);

        scanner.close();
    }
}
