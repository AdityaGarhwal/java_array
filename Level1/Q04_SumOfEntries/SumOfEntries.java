// Level 1, Program 4: Store up to 10 values and sum them
import java.util.Scanner;

class SumOfEntries {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        int maxSize = 10;
        double[] numbers = new double[maxSize];
        double total = 0.0;
        int index = 0;

        while (true) {
            // Read and validate value
            System.out.print("Enter a number (0 or negative to stop): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            double value = input.nextDouble();

            if (value <= 0) {
                break;
            }
            numbers[index] = value;
            index++;
            if (index == numbers.length) {
                break;
            }
        }

        // Show the numbers and add them
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }
        System.out.println("Total: " + total);

        // Close the Scanner
        input.close();
    }
}
