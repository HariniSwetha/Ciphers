package PermutationCipher;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the permutation key (e.g., 3 1 2): ");
        String[] keyStr = scanner.nextLine().split(" ");
        int[] key = new int[keyStr.length];
        for (int i = 0; i < keyStr.length; i++) {
            key[i] = Integer.parseInt(keyStr[i]);
        }

        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        String cipherText = PermutationCipher.encrypt(text, key);
        System.out.println("Encrypted text: " + cipherText);

        String decryptedText = PermutationCipher.decrypt(cipherText, key);
        System.out.println("Decrypted text: " + decryptedText);

        scanner.close();
    }
}
