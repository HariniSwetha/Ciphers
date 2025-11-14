package VigenereCipher;

public class VigenereCipher {

    public static String encrypt(String plainText, String key) {
        StringBuilder cipherText = new StringBuilder();
        int keyIndex = 0;
        for (char character : plainText.toCharArray()) {
            if (Character.isLetter(character)) {
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                int shift = Character.toLowerCase(key.charAt(keyIndex)) - 'a';
                cipherText.append((char) (base + (character - base + shift) % 26));
                keyIndex = (keyIndex + 1) % key.length();
            } else {
                cipherText.append(character);
            }
        }
        return cipherText.toString();
    }

    public static String decrypt(String cipherText, String key) {
        StringBuilder plainText = new StringBuilder();
        int keyIndex = 0;
        for (char character : cipherText.toCharArray()) {
            if (Character.isLetter(character)) {
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                int shift = Character.toLowerCase(key.charAt(keyIndex)) - 'a';
                plainText.append((char) (base + (character - base - shift + 26) % 26));
                keyIndex = (keyIndex + 1) % key.length();
            } else {
                plainText.append(character);
            }
        }
        return plainText.toString();
    }
}
