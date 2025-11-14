package PermutationCipher;

public class PermutationCipher {

    public static String encrypt(String plainText, int[] key) {
        plainText = plainText.toLowerCase().replaceAll("[^a-z]", "");
        while (plainText.length() % key.length != 0) {
            plainText += 'x';
        }

        StringBuilder cipherText = new StringBuilder();
        for (int i = 0; i < plainText.length(); i += key.length) {
            char[] block = new char[key.length];
            for (int j = 0; j < key.length; j++) {
                block[j] = plainText.charAt(i + key[j] - 1);
            }
            cipherText.append(block);
        }
        return cipherText.toString();
    }

    public static String decrypt(String cipherText, int[] key) {
        StringBuilder plainText = new StringBuilder();
        int[] inverseKey = new int[key.length];
        for (int i = 0; i < key.length; i++) {
            inverseKey[key[i] - 1] = i + 1;
        }

        for (int i = 0; i < cipherText.length(); i += key.length) {
            char[] block = new char[key.length];
            for (int j = 0; j < key.length; j++) {
                block[j] = cipherText.charAt(i + inverseKey[j] - 1);
            }
            plainText.append(block);
        }
        return plainText.toString();
    }
}
