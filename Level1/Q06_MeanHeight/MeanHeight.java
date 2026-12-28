// Level 1, Program 6: Mean height of a football team
import java.util.Scanner;

class MeanHeight {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        int teamSize = 11;
        double[] heights = new double[teamSize];
        double sum = 0.0;

        for (int i = 0; i < heights.length; i++) {
            // Read and validate heights
            System.out.print("Enter height of player " + (i + 1) + " in cm: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            heights[i] = input.nextDouble();

            // Ask again for a height that is not positive
            if (heights[i] <= 0) {
                System.out.println("Height must be positive.");
                i--;
                continue;
            }
            sum += heights[i];
        }

        double mean = sum / heights.length;
        System.out.println("Mean height: " + mean);

        // Close the Scanner
        input.close();
    }
}
