package CaesarCipher;

public class CaesarCipher {

    public static String encrypt(String plainText, int shift) {
        StringBuilder cipherText = new StringBuilder();
        for (char character : plainText.toCharArray()) {
            if (Character.isLetter(character)) {
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                cipherText.append((char) (base + (character - base + shift) % 26));
            } else {
                cipherText.append(character);
            }
        }
        return cipherText.toString();
    }

    public static String decrypt(String cipherText, int shift) {
        return encrypt(cipherText, 26 - shift);
    }
}
