// Level 2, Program 4: Largest and second largest digit
import java.util.Scanner;

class LargestDigitsResizable {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Read and validate number
        System.out.print("Enter a number: ");
        if (!input.hasNextLong()) {
            System.err.println("Invalid input. A number was expected.");
            System.exit(0);
        }
        long number = input.nextLong();
        if (number < 0) {
            System.err.println("Invalid value for number.");
            System.exit(0);
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        while (number != 0) {
            // Increase the array size by 10 when it is full
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index] = (int) (number % 10);
            number /= 10;
            index++;
        }

        // Find the largest and second largest distinct digits
        int largest = 0;
        int secondLargest = 0;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] < largest) {
                secondLargest = digits[i];
            }
        }
        System.out.println("Largest: " + largest);
        System.out.println("Second largest: " + secondLargest);

        // Close the Scanner
        input.close();
    }
}
