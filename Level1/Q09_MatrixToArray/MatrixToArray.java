// Level 1, Program 9: Copy a 2D array into a 1D array
import java.util.Scanner;

class MatrixToArray {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Read and validate rows
        System.out.print("Enter rows: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        int rows = input.nextInt();
        if (rows < 1 || rows > 100) {
            System.err.println("Invalid value for rows.");
            System.exit(0);
        }

        // Read and validate columns
        System.out.print("Enter columns: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        int columns = input.nextInt();
        if (columns < 1 || columns > 100) {
            System.err.println("Invalid value for columns.");
            System.exit(0);
        }

        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                // Read and validate matrix
                System.out.print("Element [" + i + "][" + j + "]: ");
                if (!input.hasNextInt()) {
                    System.err.println("Invalid input. A number was expected.");
                    System.exit(0);
                }
                matrix[i][j] = input.nextInt();
            }
        }

        // Copy every element into the 1D array
        int[] array = new int[rows * columns];
        int index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                array[index++] = matrix[i][j];
            }
        }

        System.out.print("1D array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        // Close the Scanner
        input.close();
    }
}
