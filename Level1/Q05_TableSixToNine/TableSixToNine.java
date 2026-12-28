// Level 1, Program 5: Multiplication table from 6 to 9
import java.util.Scanner;

class TableSixToNine {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Read and validate number
        System.out.print("Enter a number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        int number = input.nextInt();

        int start = 6;
        int end = 9;
        int[] multiplicationResult = new int[end - start + 1];

        // Store the results
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (start + i);
        }

        // Display the results
        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (start + i) + " = " + multiplicationResult[i]);
        }

        // Close the Scanner
        input.close();
    }
}
