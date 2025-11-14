package CipherUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class CipherUI extends JFrame {

    private JTextArea inputTextArea;
    private JComboBox<String> cipherComboBox;
    private JTextField keyTextField;
    private JTextArea outputTextArea;

    private final String[] stringCiphers = {"Caesar", "Vigenere", "Playfair", "Autokey", "Permutation", "AES", "DES"};
    private final String[] numberCiphers = {"Hill"};

    public CipherUI() {
        setTitle("Cipher UI");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input"));
        inputTextArea = new JTextArea(5, 20);
        inputPanel.add(new JScrollPane(inputTextArea), BorderLayout.CENTER);

        // Cipher Selection Panel
        JPanel cipherPanel = new JPanel(new FlowLayout());
        cipherPanel.setBorder(BorderFactory.createTitledBorder("Cipher"));
        cipherComboBox = new JComboBox<>();
        cipherPanel.add(new JLabel("Select Cipher:"));
        cipherPanel.add(cipherComboBox);
        keyTextField = new JTextField(20);
        cipherPanel.add(new JLabel("Key:"));
        cipherPanel.add(keyTextField);

        // Output Panel
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output"));
        outputTextArea = new JTextArea(5, 20);
        outputTextArea.setEditable(false);
        outputPanel.add(new JScrollPane(outputTextArea), BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton encryptButton = new JButton("Encrypt/Decrypt");
        buttonPanel.add(encryptButton);

        // Add panels to frame
        add(inputPanel, BorderLayout.NORTH);
        add(cipherPanel, BorderLayout.CENTER);
        add(outputPanel, BorderLayout.SOUTH);
        add(buttonPanel, BorderLayout.PAGE_END);

        // Action Listeners
        inputTextArea.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                updateCipherList();
            }
        });

        encryptButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performEncryption();
            }
        });

        updateCipherList();
    }

    private void updateCipherList() {
        String inputText = inputTextArea.getText();
        cipherComboBox.removeAllItems();
        if (inputText.matches("[0-9]+")) {
            for (String cipher : numberCiphers) {
                cipherComboBox.addItem(cipher);
            }
        } else {
            for (String cipher : stringCiphers) {
                cipherComboBox.addItem(cipher);
            }
        }
    }

    private void performEncryption() {
        String inputText = inputTextArea.getText();
        String selectedCipher = (String) cipherComboBox.getSelectedItem();
        String key = keyTextField.getText();
        final String[] encryptedText = {""};
        final String[] decryptedText = {""};

        if (selectedCipher == null) {
            outputTextArea.setText("Please select a cipher.");
            return;
        }

        try {
            switch (selectedCipher) {
                case "Caesar":
                    int shift = Integer.parseInt(key);
                    encryptedText[0] = CaesarCipher.encrypt(inputText, shift);
                    decryptedText[0] = CaesarCipher.decrypt(encryptedText[0], shift);
                    break;
                case "Vigenere":
                    encryptedText[0] = VigenereCipher.encrypt(inputText, key);
                    decryptedText[0] = VigenereCipher.decrypt(encryptedText[0], key);
                    break;
                case "Playfair":
                    PlayfairCipher playfair = new PlayfairCipher(key);
                    encryptedText[0] = playfair.encrypt(inputText);
                    decryptedText[0] = playfair.decrypt(encryptedText[0]);
                    break;
                case "Autokey":
                    encryptedText[0] = AutokeyCipher.encrypt(inputText, key);
                    decryptedText[0] = AutokeyCipher.decrypt(encryptedText[0], key);
                    break;
                case "Permutation":
                    String[] keyStr = key.split(" ");
                    int[] permKey = new int[keyStr.length];
                    for (int i = 0; i < keyStr.length; i++) {
                        permKey[i] = Integer.parseInt(keyStr[i]);
                    }
                    encryptedText[0] = PermutationCipher.encrypt(inputText, permKey);
                    decryptedText[0] = PermutationCipher.decrypt(encryptedText[0], permKey);
                    break;
                case "AES":
                    AES aes = new AES(key);
                    encryptedText[0] = aes.encrypt(inputText);
                    decryptedText[0] = aes.decrypt(encryptedText[0]);
                    break;
                case "DES":
                    DES des = new DES(key);
                    encryptedText[0] = des.encrypt(inputText);
                    decryptedText[0] = des.decrypt(encryptedText[0]);
                    break;
                case "Hill":
                     outputTextArea.setText("Hill cipher is not supported in this UI yet.");
                    return;
                default:
                    outputTextArea.setText("Invalid cipher selected.");
                    return;
            }
            SwingUtilities.invokeLater(() -> {
                outputTextArea.setText("Encrypted: " + encryptedText[0] + "\nDecrypted: " + decryptedText[0]);
            });
        } catch (Exception ex) {
            outputTextArea.setText("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CipherUI().setVisible(true);
            }
        });
    }
}

// Cipher Implementations (Copied from previous files)

class CaesarCipher {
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

class VigenereCipher {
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

class PlayfairCipher {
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

class AutokeyCipher {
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

class PermutationCipher {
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

class AES {
    private SecretKey secretKey;

    public AES(String key) throws Exception {
        byte[] keyBytes = new byte[16];
        byte[] providedKeyBytes = key.getBytes();
        System.arraycopy(providedKeyBytes, 0, keyBytes, 0, Math.min(providedKeyBytes.length, keyBytes.length));
        this.secretKey = new javax.crypto.spec.SecretKeySpec(keyBytes, "AES");
    }

    public String encrypt(String plainText) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public String decrypt(String cipherText) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(cipherText));
        return new String(decryptedBytes);
    }
}

class DES {
    private SecretKey secretKey;

    public DES(String key) throws Exception {
        byte[] keyBytes = new byte[8];
        byte[] providedKeyBytes = key.getBytes();
        System.arraycopy(providedKeyBytes, 0, keyBytes, 0, Math.min(providedKeyBytes.length, keyBytes.length));
        this.secretKey = new javax.crypto.spec.SecretKeySpec(keyBytes, "DES");
    }

    public String encrypt(String plainText) throws Exception {
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public String decrypt(String cipherText) throws Exception {
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(cipherText));
        return new String(decryptedBytes);
    }
}