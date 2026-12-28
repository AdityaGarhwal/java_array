// Level 2, Program 6: BMI using separate arrays
import java.util.Scanner;

class TeamBmi {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Read and validate number
        System.out.print("Enter number of persons: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        int number = input.nextInt();
        if (number < 1 || number > 1000) {
            System.err.println("Invalid value for number.");
            System.exit(0);
        }

        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmiValues = new double[number];
        String[] weightStatus = new String[number];

        for (int i = 0; i < weight.length; i++) {
            // Repeat until a positive value is entered
            do {
                // Read and validate weight
                System.out.print("Weight (kg) of person " + (i + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.err.println("Invalid input. A number was expected.");
                    System.exit(0);
                }
                weight[i] = input.nextDouble();
            } while (weight[i] <= 0);

            // Repeat until a positive value is entered
            do {
                // Read and validate height
                System.out.print("Height (cm) of person " + (i + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.err.println("Invalid input. A number was expected.");
                    System.exit(0);
                }
                height[i] = input.nextDouble();
            } while (height[i] <= 0);

            double heightInMetres = height[i] / 100;
            double bmi = weight[i] / (heightInMetres * heightInMetres);
            bmiValues[i] = bmi;
            String status;
            if (bmi < 18.5) {
                status = "Underweight";
            } else if (bmi < 25) {
                status = "Normal";
            } else if (bmi < 40) {
                status = "Overweight";
            } else {
                status = "Obese";
            }
            weightStatus[i] = status;
        }

        for (int i = 0; i < weight.length; i++) {
            System.out.println("Height: " + height[i] + ", Weight: " + weight[i]
                    + ", BMI: " + bmiValues[i] + ", Status: " + weightStatus[i]);
        }

        // Close the Scanner
        input.close();
    }
}
