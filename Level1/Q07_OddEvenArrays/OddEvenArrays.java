// Level 1, Program 7: Save odd and even numbers into arrays
import java.util.Scanner;

class OddEvenArrays {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Read and validate number
        System.out.print("Enter a natural number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        int number = input.nextInt();
        if (number < 1 || number > 1000000) {
            System.err.println("Invalid value for number.");
            System.exit(0);
        }

        int size = number / 2 + 1;
        int[] odd = new int[size];
        int[] even = new int[size];
        int oddIndex = 0;
        int evenIndex = 0;

        // Put each number into the matching array
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                even[evenIndex++] = i;
            } else {
                odd[oddIndex++] = i;
            }
        }

        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(odd[i] + " ");
        }
        System.out.print("\nEven numbers: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(even[i] + " ");
        }
        System.out.println();

        // Close the Scanner
        input.close();
    }
}
