package VigenereCipher;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        System.out.print("Enter the key: ");
        String key = scanner.nextLine();

        String cipherText = VigenereCipher.encrypt(text, key);
        System.out.println("Encrypted text: " + cipherText);

        String decryptedText = VigenereCipher.decrypt(cipherText, key);
        System.out.println("Decrypted text: " + decryptedText);

        scanner.close();
    }
}
