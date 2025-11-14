package SHA256;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text to hash: ");
        String text = scanner.nextLine();

        String hash = SHA256.hash(text);
        System.out.println("SHA-256 Hash: " + hash);

        scanner.close();
    }
}
