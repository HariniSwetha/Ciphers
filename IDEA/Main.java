package IDEA;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            IDEA idea = new IDEA();
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter the text to encrypt: ");
            String text = scanner.nextLine();

            String encryptedText = idea.encrypt(text);
            System.out.println("Encrypted text: " + encryptedText);

            String decryptedText = idea.decrypt(encryptedText);
            System.out.println("Decrypted text: " + decryptedText);

            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
