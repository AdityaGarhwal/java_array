// Level 2, Program 2: Youngest and tallest of three friends
import java.util.Scanner;

class YoungestAndTallestArray {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            // Read and validate ages
            System.out.print("Age of " + names[i] + ": ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            ages[i] = input.nextInt();
            if (ages[i] <= 0) {
                System.err.println("Invalid value for ages[i].");
                System.exit(0);
            }

            // Read and validate heights
            System.out.print("Height of " + names[i] + " in cm: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            heights[i] = input.nextDouble();
            if (heights[i] <= 0) {
                System.err.println("Invalid value for heights[i].");
                System.exit(0);
            }
        }

        // Find the positions of the youngest and tallest
        int youngest = 0;
        int tallest = 0;
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngest]) {
                youngest = i;
            }
            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }
        System.out.println("Youngest: " + names[youngest]);
        System.out.println("Tallest: " + names[tallest]);

        // Close the Scanner
        input.close();
    }
}
