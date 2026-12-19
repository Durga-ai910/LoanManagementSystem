package loan;

public abstract class Loan {

    private String customerName;
    private double loanAmount;
    private double annualInterestRate;
    private int tenureYears;

    public Loan(String customerName, double loanAmount,
                double annualInterestRate, int tenureYears) {

        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.annualInterestRate = annualInterestRate;
        this.tenureYears = tenureYears;
    }

    // Getters
    public String getCustomerName() {
        return customerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public int getTenureYears() {
        return tenureYears;
    }

    // Abstract method
    public abstract double calculateEMI();

    // Common method
    public void displayLoanDetails() {

        System.out.println(ConsoleColors.CYAN + "\n========== LOAN DETAILS ==========" + ConsoleColors.RESET);

        System.out.println(ConsoleColors.YELLOW + "Customer Name: " + ConsoleColors.RESET + customerName);
        System.out.println(ConsoleColors.YELLOW + "Loan Amount: Rs." + ConsoleColors.RESET + loanAmount);
        System.out.println(ConsoleColors.YELLOW + "Interest Rate: " + ConsoleColors.RESET + annualInterestRate + "%");
        System.out.println(ConsoleColors.YELLOW + "Tenure: " + ConsoleColors.RESET + tenureYears + " years");

        System.out.printf(ConsoleColors.GREEN + "Monthly EMI: Rs.%.2f%n" + ConsoleColors.RESET, calculateEMI());

        System.out.println(ConsoleColors.CYAN + "==================================" + ConsoleColors.RESET);
    }
}