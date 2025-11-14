package AutokeyCipher;

public class AutokeyCipher {

    public static String encrypt(String plainText, String key) {
        plainText = plainText.toLowerCase().replaceAll("[^a-z]", "");
        key = key.toLowerCase().replaceAll("[^a-z]", "");
        String keyStream = key + plainText;
        StringBuilder cipherText = new StringBuilder();

        for (int i = 0; i < plainText.length(); i++) {
            int shift = keyStream.charAt(i) - 'a';
            char character = plainText.charAt(i);
            cipherText.append((char) ('a' + (character - 'a' + shift) % 26));
        }
        return cipherText.toString();
    }

    public static String decrypt(String cipherText, String key) {
        cipherText = cipherText.toLowerCase().replaceAll("[^a-z]", "");
        key = key.toLowerCase().replaceAll("[^a-z]", "");
        StringBuilder plainText = new StringBuilder();

        for (int i = 0; i < cipherText.length(); i++) {
            int shift;
            if (i < key.length()) {
                shift = key.charAt(i) - 'a';
            } else {
                shift = plainText.charAt(i - key.length()) - 'a';
            }
            char character = cipherText.charAt(i);
            plainText.append((char) ('a' + (character - 'a' - shift + 26) % 26));
        }
        return plainText.toString();
    }
}
