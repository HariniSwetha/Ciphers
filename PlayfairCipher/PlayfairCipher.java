package PlayfairCipher;

public class PlayfairCipher {
    private char[][] keyMatrix;

    public PlayfairCipher(String key) {
        generateKeyMatrix(key);
    }

    private void generateKeyMatrix(String key) {
        keyMatrix = new char[5][5];
        String keyString = key.toLowerCase().replaceAll("[^a-z]", "").replaceAll("j", "i");
        String alphabet = "abcdefghiklmnopqrstuvwxyz";
        String matrixString = "";

        for (char c : keyString.toCharArray()) {
            if (matrixString.indexOf(c) == -1) {
                matrixString += c;
            }
        }

        for (char c : alphabet.toCharArray()) {
            if (matrixString.indexOf(c) == -1) {
                matrixString += c;
            }
        }

        int index = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                keyMatrix[i][j] = matrixString.charAt(index++);
            }
        }
    }

    private String prepareText(String text) {
        text = text.toLowerCase().replaceAll("[^a-z]", "").replaceAll("j", "i");
        StringBuilder preparedText = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            if (i + 1 == text.length()) {
                preparedText.append(text.charAt(i)).append('x');
                break;
            }
            if (text.charAt(i) == text.charAt(i + 1)) {
                preparedText.append(text.charAt(i)).append('x');
                i--;
            } else {
                preparedText.append(text.charAt(i)).append(text.charAt(i + 1));
            }
        }
        return preparedText.toString();
    }

    public String encrypt(String plainText) {
        String preparedText = prepareText(plainText);
        StringBuilder cipherText = new StringBuilder();

        for (int i = 0; i < preparedText.length(); i += 2) {
            char a = preparedText.charAt(i);
            char b = preparedText.charAt(i + 1);
            int[] posA = findPosition(a);
            int[] posB = findPosition(b);

            if (posA[0] == posB[0]) { // Same row
                cipherText.append(keyMatrix[posA[0]][(posA[1] + 1) % 5]);
                cipherText.append(keyMatrix[posB[0]][(posB[1] + 1) % 5]);
            } else if (posA[1] == posB[1]) { // Same column
                cipherText.append(keyMatrix[(posA[0] + 1) % 5][posA[1]]);
                cipherText.append(keyMatrix[(posB[0] + 1) % 5][posB[1]]);
            } else { // Rectangle
                cipherText.append(keyMatrix[posA[0]][posB[1]]);
                cipherText.append(keyMatrix[posB[0]][posA[1]]);
            }
        }
        return cipherText.toString();
    }

    public String decrypt(String cipherText) {
        StringBuilder plainText = new StringBuilder();

        for (int i = 0; i < cipherText.length(); i += 2) {
            char a = cipherText.charAt(i);
            char b = cipherText.charAt(i + 1);
            int[] posA = findPosition(a);
            int[] posB = findPosition(b);

            if (posA[0] == posB[0]) { // Same row
                plainText.append(keyMatrix[posA[0]][(posA[1] - 1 + 5) % 5]);
                plainText.append(keyMatrix[posB[0]][(posB[1] - 1 + 5) % 5]);
            } else if (posA[1] == posB[1]) { // Same column
                plainText.append(keyMatrix[(posA[0] - 1 + 5) % 5][posA[1]]);
                plainText.append(keyMatrix[(posB[0] - 1 + 5) % 5][posB[1]]);
            } else { // Rectangle
                plainText.append(keyMatrix[posA[0]][posB[1]]);
                plainText.append(keyMatrix[posB[0]][posA[1]]);
            }
        }
        return plainText.toString();
    }

    private int[] findPosition(char c) {
        int[] pos = new int[2];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (keyMatrix[i][j] == c) {
                    pos[0] = i;
                    pos[1] = j;
                    return pos;
                }
            }
        }
        return null;
    }
}
