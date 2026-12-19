package loan;

import java.util.Scanner;

public class LoanOperations {

    private Scanner sc;

    public LoanOperations(Scanner sc) {
        this.sc = sc;
    }

    public void start() {

        int choice;

        do {
            System.out.println(ConsoleColors.CYAN + "\n================================");
            System.out.println("       LOAN MANAGEMENT SYSTEM");
            System.out.println("================================" + ConsoleColors.RESET);

            System.out.println(ConsoleColors.GREEN + "1. Calculate Loan EMI");
            System.out.println(ConsoleColors.YELLOW + "2. Compare Loan Types");
            System.out.println(ConsoleColors.RED + "3. Exit" + ConsoleColors.RESET);

            choice = readInt("\nEnter your choice: ");

            switch (choice) {
                case 1:
                    calculateLoan();
                    break;

                case 2:
                    compareLoans();
                    break;

                case 3:
                    System.out.println(ConsoleColors.GREEN
                            + "\nThank you for using Smart Finance!"
                            + ConsoleColors.RESET);
                    break;

                default:
                    System.out.println(ConsoleColors.RED
                            + "Invalid choice! Try again."
                            + ConsoleColors.RESET);
            }

        } while (choice != 3);
    }

    private void calculateLoan() {

        System.out.println(ConsoleColors.PURPLE
                + "\n----- SELECT LOAN TYPE -----"
                + ConsoleColors.RESET);

        System.out.println("1. Home Loan");
        System.out.println("2. Personal Loan");
        System.out.println("3. Car Loan");

        int type = readInt("Choose loan type: ");

        if (type < 1 || type > 3) {
            System.out.println(ConsoleColors.RED
                    + "Invalid loan type!"
                    + ConsoleColors.RESET);
            return;
        }

        System.out.print("Enter customer name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println(ConsoleColors.RED
                    + "Name cannot be empty!"
                    + ConsoleColors.RESET);
            return;
        }

        double amount = readPositiveDouble("Enter loan amount: ");
        double rate = readPositiveDouble("Enter annual interest rate (%): ");
        int years = readPositiveInt("Enter tenure in years: ");

        Loan loan = createLoan(type, name, amount, rate, years);

        if (loan != null) {
            System.out.println(ConsoleColors.GREEN
                    + "\nLoan details generated successfully!"
                    + ConsoleColors.RESET);

            loan.displayLoanDetails();
        }
    }

    private Loan createLoan(int type, String name, double amount,
                            double rate, int years) {

        switch (type) {
            case 1:
                return new HomeLoan(name, amount, rate, years);

            case 2:
                return new PersonalLoan(name, amount, rate, years);

            case 3:
                return new CarLoan(name, amount, rate, years);

            default:
                return null;
        }
    }

    private void compareLoans() {

        System.out.println(ConsoleColors.CYAN
                + "\n========== LOAN COMPARISON =========="
                + ConsoleColors.RESET);

        double amount = readPositiveDouble("Enter loan amount: ");
        int years = readPositiveInt("Enter tenure in years: ");

        double homeRate = readPositiveDouble("Home loan interest rate (%): ");
        double personalRate = readPositiveDouble("Personal loan interest rate (%): ");
        double carRate = readPositiveDouble("Car loan interest rate (%): ");

        Loan[] loans = {
            new HomeLoan("Comparison", amount, homeRate, years),
            new PersonalLoan("Comparison", amount, personalRate, years),
            new CarLoan("Comparison", amount, carRate, years)
        };

        String[] names = {
            "Home Loan",
            "Personal Loan",
            "Car Loan"
        };

        System.out.println(ConsoleColors.YELLOW
                + "\n----------- EMI COMPARISON -----------"
                + ConsoleColors.RESET);

        for (int i = 0; i < loans.length; i++) {
            System.out.printf("%-18s Rs. %.2f%n",
                    names[i], loans[i].calculateEMI());
        }

        System.out.println(ConsoleColors.CYAN
                + "--------------------------------------"
                + ConsoleColors.RESET);
    }

    private int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColors.RED
                        + "Please enter a valid whole number!"
                        + ConsoleColors.RESET);
            }
        }
    }

    private double readPositiveDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine().trim());

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

                System.out.println(ConsoleColors.RED
                        + "Enter a valid positive value!"
                        + ConsoleColors.RESET);

            } catch (NumberFormatException e) {
                System.out.println(ConsoleColors.RED
                        + "Please enter a valid number!"
                        + ConsoleColors.RESET);
            }
        }
    }

    private int readPositiveInt(String message) {
        while (true) {
            int value = readInt(message);

            if (value > 0) {
                return value;
            }

            System.out.println(ConsoleColors.RED
                    + "Value must be greater than zero!"
                    + ConsoleColors.RESET);
        }
    }
}