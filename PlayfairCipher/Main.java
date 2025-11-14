package PlayfairCipher;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the key: ");
        String key = scanner.nextLine();

        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        PlayfairCipher playfairCipher = new PlayfairCipher(key);

        String cipherText = playfairCipher.encrypt(text);
        System.out.println("Encrypted text: " + cipherText);

        String decryptedText = playfairCipher.decrypt(cipherText);
        System.out.println("Decrypted text: " + decryptedText);

        scanner.close();
    }
}
