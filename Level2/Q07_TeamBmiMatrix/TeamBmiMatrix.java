// Level 2, Program 7: BMI using a 2D array
import java.util.Scanner;

class TeamBmiMatrix {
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

        // Columns: 0 = weight, 1 = height, 2 = BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < personData.length; i++) {
            // Repeat until a positive value is entered
            do {
                // Read and validate personData
                System.out.print("Weight (kg) of person " + (i + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.err.println("Invalid input. A number was expected.");
                    System.exit(0);
                }
                personData[i][0] = input.nextDouble();
            } while (personData[i][0] <= 0);

            // Repeat until a positive value is entered
            do {
                // Read and validate personData
                System.out.print("Height (cm) of person " + (i + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.err.println("Invalid input. A number was expected.");
                    System.exit(0);
                }
                personData[i][1] = input.nextDouble();
            } while (personData[i][1] <= 0);

            double heightInMetres = personData[i][1] / 100;
            double bmi = personData[i][0] / (heightInMetres * heightInMetres);
            personData[i][2] = bmi;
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

        for (int i = 0; i < personData.length; i++) {
            System.out.println("Height: " + personData[i][1] + ", Weight: " + personData[i][0]
                    + ", BMI: " + personData[i][2] + ", Status: " + weightStatus[i]);
        }

        // Close the Scanner
        input.close();
    }
}
