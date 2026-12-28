// Level 2, Program 10: Frequency of each digit
import java.util.Scanner;

class DigitFrequency {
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

        // Count how often each digit appears
        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " appears " + frequency[i] + " time(s)");
            }
        }

        // Close the Scanner
        input.close();
    }
}
