package loan;

public class PersonalLoan extends Loan {

    public PersonalLoan(String customerName, double loanAmount,
                        double annualInterestRate, int tenureYears) {

        super(customerName, loanAmount, annualInterestRate, tenureYears);
    }

    @Override
    public double calculateEMI() {

        double principal = getLoanAmount();
        double monthlyRate = getAnnualInterestRate() / (12 * 100);
        int months = getTenureYears() * 12;

        if (monthlyRate == 0) {
            return principal / months;
        }

        double power = Math.pow(1 + monthlyRate, months);

        return principal * monthlyRate * power / (power - 1);
    }
}