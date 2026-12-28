// Level 2, Program 5: Reverse a number using arrays
import java.util.Scanner;

class ReverseNumber {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Read and validate number
        System.out.print("Enter a number: ");
        if (!input.hasNextLong()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        long number = input.nextLong();
        if (number < 0) {
            System.err.println("Invalid value for number.");
            System.exit(0);
        }

        // Count the digits (zero has one digit)
        int count = 0;
        long temp = number;
        do {
            count++;
            temp /= 10;
        } while (temp > 0);

        // Save the digits in an array, last digit first
        int[] digits = new int[count];
        long remaining = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (remaining % 10);
            remaining /= 10;
        }

        // digits holds the last digit first, so rebuild the original order
        int[] original = new int[digits.length];
        for (int i = 0; i < original.length; i++) {
            original[i] = digits[digits.length - 1 - i];
        }

        // Display the original array in reverse order
        System.out.print("Reversed number: ");
        for (int i = original.length - 1; i >= 0; i--) {
            System.out.print(original[i]);
        }
        System.out.println();

        // Close the Scanner
        input.close();
    }
}
