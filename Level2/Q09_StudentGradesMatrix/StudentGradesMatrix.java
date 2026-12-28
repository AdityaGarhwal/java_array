// Level 2, Program 9: Percentage and grade using a 2D array
import java.util.Scanner;

class StudentGradesMatrix {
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

        // Columns: physics, chemistry, maths
        double[][] marks = new double[number][3];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        for (int i = 0; i < percentages.length; i++) {
            // Read and validate marks
            System.out.print("Physics marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            marks[i][0] = input.nextDouble();

            // Read and validate marks
            System.out.print("Chemistry marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            marks[i][1] = input.nextDouble();

            // Read and validate marks
            System.out.print("Maths marks of student " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            marks[i][2] = input.nextDouble();

            // Repeat this student if any mark is out of range
            if (marks[i][0] < 0 || marks[i][0] > 100 || marks[i][1] < 0 || marks[i][1] > 100
                    || marks[i][2] < 0 || marks[i][2] > 100) {
                System.out.println("Marks must be between 0 and 100.");
                i--;
                continue;
            }
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3;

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
            System.out.println("Physics: " + marks[i][0] + ", Chemistry: " + marks[i][1] + ", Maths: " + marks[i][2]
                    + ", Percentage: " + percentages[i] + ", Grade: " + grades[i]);
        }

        // Close the Scanner
        input.close();
    }
}
