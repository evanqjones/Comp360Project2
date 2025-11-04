public class SeniorDeveloper extends Employee {
    private static final double BASE_MONTHLY_RATE = 15000.00;
    private static final double STANDARD_BONUS = 5000.00;
    private static final double SALARY_BONUS_PERCENTAGE = 0.01; // 1%
    private static final int STOCKS_GRANTED = 100;

    public SeniorDeveloper(String last, String first, String social) {
        super(last, first, social);
        this.monthlyRate = BASE_MONTHLY_RATE;
    }

    @Override
    public double calculateAnnualPayment(boolean hasBonus) {
        double annualSalary = monthlyRate * 12;
        if (hasBonus) {
            double salaryBonus = annualSalary * SALARY_BONUS_PERCENTAGE;
            annualSalary += STANDARD_BONUS + salaryBonus;
            // Note: Stocks are a non-cash bonus, not added to the payment calculation.
        }
        return annualSalary;
    }

    @Override
    public String getPaymentDetails(boolean hasBonus) {
        double totalPayment = calculateAnnualPayment(hasBonus);
        double annualSalary = monthlyRate * 12;

        StringBuilder details = new StringBuilder();
        details.append("--- Senior Developer Annual Payment ---\n");
        details.append(getBasicInfo()).append("\n");
        details.append("Base Annual Salary: ").append(formatCurrency(annualSalary)).append("\n");

        if (hasBonus) {
            double salaryBonus = annualSalary * SALARY_BONUS_PERCENTAGE;
            details.append("Standard Bonus: ").append(formatCurrency(STANDARD_BONUS)).append("\n");
            details.append("Additional 1% Salary Bonus: ").append(formatCurrency(salaryBonus)).append("\n");
            details.append("Special Non-Cash Bonus: **").append(STOCKS_GRANTED).append(" Stocks**\n");
        } else {
            details.append("Bonus Not Granted.\n");
        }

        details.append("**Total Annual Payment:** ").append(formatCurrency(totalPayment)).append("\n");
        return details.toString();
    }
}