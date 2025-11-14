package HillCipher;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the 2x2 key matrix (4 integers separated by spaces):");
        int[][] keyMatrix = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                keyMatrix[i][j] = scanner.nextInt();
            }
        }
        scanner.nextLine(); // consume the newline

        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        try {
            HillCipher hillCipher = new HillCipher(keyMatrix);

            String cipherText = hillCipher.encrypt(text);
            System.out.println("Encrypted text: " + cipherText);

            String decryptedText = hillCipher.decrypt(cipherText);
            System.out.println("Decrypted text: " + decryptedText);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}
