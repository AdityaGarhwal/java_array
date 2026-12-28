// Level 2, Program 8: Percentage and grade of students
import java.util.Scanner;

class StudentGrades {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Read and validate number
        System.out.print("Enter number of students: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        int number = input.nextInt();
        if (number < 1 || number > 1000) {
            System.err.println("Invalid value for number.");
            System.exit(0);
        }

        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        for (int i = 0; i < percentages.length; i++) {
            // Read and validate physics
            System.out.print("Physics marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            physics[i] = input.nextDouble();

            // Read and validate chemistry
            System.out.print("Chemistry marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            chemistry[i] = input.nextDouble();

            // Read and validate maths
            System.out.print("Maths marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            maths[i] = input.nextDouble();

            // Repeat this student if any mark is out of range
            if (physics[i] < 0 || physics[i] > 100 || chemistry[i] < 0 || chemistry[i] > 100
                    || maths[i] < 0 || maths[i] > 100) {
                System.out.println("Marks must be between 0 and 100.");
                i--;
                continue;
            }
            percentages[i] = (physics[i] + chemistry[i] + maths[i]) / 3;

            if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else if (percentages[i] >= 40) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        for (int i = 0; i < percentages.length; i++) {
            System.out.println("Physics: " + physics[i] + ", Chemistry: " + chemistry[i] + ", Maths: " + maths[i]
                    + ", Percentage: " + percentages[i] + ", Grade: " + grades[i]);
        }

        // Close the Scanner
        input.close();
    }
}
