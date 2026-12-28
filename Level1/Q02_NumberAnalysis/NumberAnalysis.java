// Level 1, Program 2: Positive, negative, zero, even and odd
import java.util.Scanner;

class NumberAnalysis {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        int size = 5;
        int[] numbers = new int[size];

        for (int i = 0; i < numbers.length; i++) {
            // Read and validate numbers
            System.out.print("Enter number " + (i + 1) + ": ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            numbers[i] = input.nextInt();
        }

        // Classify each number
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                System.out.println(numbers[i] + " is positive and " + (numbers[i] % 2 == 0 ? "even" : "odd"));
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative");
            } else {
                System.out.println("zero");
            }
        }

        // Compare the first and last elements
        int first = numbers[0];
        int last = numbers[numbers.length - 1];
        if (first == last) {
            System.out.println("First and last elements are equal");
        } else if (first > last) {
            System.out.println("First element is greater than the last");
        } else {
            System.out.println("First element is less than the last");
        }

        // Close the Scanner
        input.close();
    }
}
