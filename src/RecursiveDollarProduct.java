import java.util.Scanner;

public class RecursiveDollarProduct {

    // Recursively prompts the user for totalNeeded dollar amounts and stores them in an array
    public static double[] collectDollarBills(Scanner scanner, int currentIndex, int totalNeeded) {
        if (currentIndex == totalNeeded) {
            return new double[totalNeeded];
        }

        double bill;
        while (true) {
            System.out.print("Enter dollar bill " + (currentIndex + 1) + " of " + totalNeeded + ": $");
            if (scanner.hasNextDouble()) {
                bill = scanner.nextDouble();
                break;
            } else {
                System.out.println("Invalid input. Please enter a valid dollar amount.");
                scanner.next(); // Clear invalid token
            }
        }

        double[] bills = collectDollarBills(scanner, currentIndex + 1, totalNeeded);
        bills[currentIndex] = bill;
        return bills;
    }

    // Recursively calculates the product of all dollar amounts in the array
    public static double multiplyDollarBillsRecursive(double[] bills, int index) {
        if (index == bills.length) {
            return 1.0; // Multiplicative identity
        }

        return bills[index] * multiplyDollarBillsRecursive(bills, index + 1);
    }

    public static void main(String[] args) {
        final int TOTAL_BILLS = 5;

        try (Scanner scanner = new Scanner(System.in)) {
            double[] bills = collectDollarBills(scanner, 0, TOTAL_BILLS);
            double product = multiplyDollarBillsRecursive(bills, 0);
            System.out.printf("Product of the %d dollar bills: $%.2f%n", TOTAL_BILLS, product);
        }
    }
}