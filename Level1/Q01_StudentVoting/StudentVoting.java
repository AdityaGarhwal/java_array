// Level 1, Program 1: Voting eligibility of 10 students
import java.util.Scanner;

class StudentVoting {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        int studentCount = 10;
        int votingAge = 18;
        int[] ages = new int[studentCount];

        for (int i = 0; i < ages.length; i++) {
            // Read and validate ages
            System.out.print("Enter age of student " + (i + 1) + ": ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. A number was expected.");
                System.exit(0);
            }
            ages[i] = input.nextInt();
        }

        // Check each age
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= votingAge) {
                System.out.println("The student with the age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote.");
            }
        }

        // Close the Scanner
        input.close();
    }
}
