package SBox;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a 4-bit value (0-15) to substitute: ");
        int input = scanner.nextInt();

        if (input < 0 || input > 15) {
            System.out.println("Invalid input. Please enter a value between 0 and 15.");
        } else {
            int output = SBox.substitute(input);
            System.out.println("Substituted value: " + output);
        }

        scanner.close();
    }
}
