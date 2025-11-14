package HillCipher;

public class HillCipher {

    private int[][] keyMatrix;
    private int[][] inverseKeyMatrix;

    public HillCipher(int[][] keyMatrix) {
        this.keyMatrix = keyMatrix;
        this.inverseKeyMatrix = calculateInverseKeyMatrix(keyMatrix);
    }

    private int[][] calculateInverseKeyMatrix(int[][] keyMatrix) {
        int det = keyMatrix[0][0] * keyMatrix[1][1] - keyMatrix[0][1] * keyMatrix[1][0];
        det = (det % 26 + 26) % 26;
        int detInv = -1;
        for (int i = 0; i < 26; i++) {
            if ((det * i) % 26 == 1) {
                detInv = i;
                break;
            }
        }

        if (detInv == -1) {
            throw new IllegalArgumentException("Determinant is not invertible modulo 26");
        }

        int[][] inverseKeyMatrix = new int[2][2];
        inverseKeyMatrix[0][0] = (keyMatrix[1][1] * detInv) % 26;
        inverseKeyMatrix[0][1] = (-keyMatrix[0][1] * detInv) % 26;
        inverseKeyMatrix[1][0] = (-keyMatrix[1][0] * detInv) % 26;
        inverseKeyMatrix[1][1] = (keyMatrix[0][0] * detInv) % 26;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (inverseKeyMatrix[i][j] < 0) {
                    inverseKeyMatrix[i][j] += 26;
                }
            }
        }

        return inverseKeyMatrix;
    }

    public String encrypt(String plainText) {
        plainText = plainText.toLowerCase().replaceAll("[^a-z]", "");
        if (plainText.length() % 2 != 0) {
            plainText += 'x';
        }

        StringBuilder cipherText = new StringBuilder();
        for (int i = 0; i < plainText.length(); i += 2) {
            int[] vector = {plainText.charAt(i) - 'a', plainText.charAt(i + 1) - 'a'};
            int[] result = new int[2];
            result[0] = (keyMatrix[0][0] * vector[0] + keyMatrix[0][1] * vector[1]) % 26;
            result[1] = (keyMatrix[1][0] * vector[0] + keyMatrix[1][1] * vector[1]) % 26;
            cipherText.append((char) (result[0] + 'a'));
            cipherText.append((char) (result[1] + 'a'));
        }
        return cipherText.toString();
    }

    public String decrypt(String cipherText) {
        StringBuilder plainText = new StringBuilder();
        for (int i = 0; i < cipherText.length(); i += 2) {
            int[] vector = {cipherText.charAt(i) - 'a', cipherText.charAt(i + 1) - 'a'};
            int[] result = new int[2];
            result[0] = (inverseKeyMatrix[0][0] * vector[0] + inverseKeyMatrix[0][1] * vector[1]) % 26;
            result[1] = (inverseKeyMatrix[1][0] * vector[0] + inverseKeyMatrix[1][1] * vector[1]) % 26;
            plainText.append((char) (result[0] + 'a'));
            plainText.append((char) (result[1] + 'a'));
        }
        return plainText.toString();
    }
}
