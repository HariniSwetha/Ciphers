package EnigmaMachine;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Rotor I from the historical Enigma
        String rotor = "ekmflgdqvzntowyhxuspaibrcj";
        // Reflector B from the historical Enigma
        String reflector = "yruhqsldpxngokmiebfzcwvjat";

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the initial rotor position (0-25): ");
        int initialPosition = scanner.nextInt();
        scanner.nextLine(); // consume the newline

        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        EnigmaMachine enigmaMachine = new EnigmaMachine(rotor, reflector, initialPosition);

        StringBuilder encryptedText = new StringBuilder();
        for (char character : text.toLowerCase().replaceAll("[^a-z]", "").toCharArray()) {
            encryptedText.append(enigmaMachine.encrypt(character));
        }

        System.out.println("Encrypted text: " + encryptedText.toString());
        
        // Note: Decryption is the same as encryption for the Enigma machine
        EnigmaMachine enigmaMachineForDecryption = new EnigmaMachine(rotor, reflector, initialPosition);
        StringBuilder decryptedText = new StringBuilder();
        for (char character : encryptedText.toString().toCharArray()) {
            decryptedText.append(enigmaMachineForDecryption.encrypt(character));
        }
        System.out.println("Decrypted text: " + decryptedText.toString());


        scanner.close();
    }
}
