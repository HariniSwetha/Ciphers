package AES;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            AES aes = new AES();
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter the text to encrypt: ");
            String text = scanner.nextLine();

            String encryptedText = aes.encrypt(text);
            System.out.println("Encrypted text: " + encryptedText);

            String decryptedText = aes.decrypt(encryptedText);
            System.out.println("Decrypted text: " + decryptedText);

            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
