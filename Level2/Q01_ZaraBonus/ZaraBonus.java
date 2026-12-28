// Level 2, Program 1: Bonus and salaries of 10 employees
import java.util.Scanner;

class ZaraBonus {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        int employeeCount = 10;
        int serviceLimit = 5;
        double highRate = 0.05;
        double lowRate = 0.02;
        double[] salary = new double[employeeCount];
        double[] service = new double[employeeCount];
        double[] bonus = new double[employeeCount];
        double[] newSalary = new double[employeeCount];
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        // Take input, repeating the same employee if it is invalid
        for (int i = 0; i < salary.length; i++) {
            System.out.print("Employee " + (i + 1) + " salary and years of service: ");
            boolean isValid = input.hasNextDouble();
            if (isValid) {
                salary[i] = input.nextDouble();
                isValid = input.hasNextDouble();
            }
            if (isValid) {
                service[i] = input.nextDouble();
                isValid = salary[i] > 0 && service[i] >= 0;
            }
            if (!isValid) {
                System.out.println("Invalid input, please enter again.");
                input.nextLine();
                i--;
            }
        }

        // Calculate the bonus, new salary and totals
        for (int i = 0; i < salary.length; i++) {
            double rate = service[i] > serviceLimit ? highRate : lowRate;
            bonus[i] = salary[i] * rate;
            newSalary[i] = salary[i] + bonus[i];
            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.println("Total bonus: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);

        // Close the Scanner
        input.close();
    }
}
