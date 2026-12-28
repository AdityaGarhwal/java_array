// Level 1, Program 3: Multiplication table from 1 to 10
import java.util.Scanner;

class MultiplicationTableArray {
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

        int start = 1;
        int end = 10;
        int[] table = new int[end - start + 1];

        // Store the results
        for (int i = 0; i < table.length; i++) {
            table[i] = number * (start + i);
        }

        // Display the results
        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " * " + (start + i) + " = " + table[i]);
        }

        // Close the Scanner
        input.close();
    }
}
