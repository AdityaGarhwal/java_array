// Level 1, Program 10: FizzBuzz saved in a String array
import java.util.Scanner;

class FizzBuzzArray {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Read and validate number
        System.out.print("Enter a positive number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        int number = input.nextInt();
        if (number < 1 || number > 1000000) {
            System.err.println("Invalid value for number.");
            System.exit(0);
        }

        String[] results = new String[number + 1];

        // Save the result for every index from 0 to number
        for (int i = 0; i < results.length; i++) {
            if (i % 15 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Display from position 1, as in the expected output
        for (int i = 1; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }

        // Close the Scanner
        input.close();
    }
}
