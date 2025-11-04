public class NewDeveloper extends Employee {
    private static final double BASE_MONTHLY_RATE = 10000.00;
    private static final double STANDARD_BONUS = 5000.00;

    public NewDeveloper(String last, String first, String social) {
        super(last, first, social);
        this.monthlyRate = BASE_MONTHLY_RATE; // Set specific rate
    }

    @Override
    public double calculateAnnualPayment(boolean hasBonus) {
        double annualSalary = monthlyRate * 12;
        if (hasBonus) {
            annualSalary += STANDARD_BONUS;
        }
        return annualSalary;
    }

    @Override
    public String getPaymentDetails(boolean hasBonus) {
        double totalPayment = calculateAnnualPayment(hasBonus);
        double annualSalary = monthlyRate * 12;

        StringBuilder details = new StringBuilder();
        details.append("--- New Developer Annual Payment ---\n");
        details.append(getBasicInfo()).append("\n");
        details.append("Base Annual Salary: ").append(formatCurrency(annualSalary)).append("\n");

        if (hasBonus) {
            details.append("Standard Bonus: ").append(formatCurrency(STANDARD_BONUS)).append("\n");
        } else {
            details.append("Bonus Not Granted.\n");
        }

        details.append("**Total Annual Payment:** ").append(formatCurrency(totalPayment)).append("\n");
        return details.toString();
    }
}