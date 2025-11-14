package DES;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            DES des = new DES();
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter the text to encrypt: ");
            String text = scanner.nextLine();

            String encryptedText = des.encrypt(text);
            System.out.println("Encrypted text: " + encryptedText);

            String decryptedText = des.decrypt(encryptedText);
            System.out.println("Decrypted text: " + decryptedText);

            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
