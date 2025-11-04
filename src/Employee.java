import java.text.DecimalFormat;

public abstract class Employee {
    protected String lastName;
    protected String firstName;
    protected String ssn;
    protected double monthlyRate;

    private static final DecimalFormat currency = new DecimalFormat("$#,##0.00");

    public Employee(String last, String first, String social) {
        this.lastName = last;
        this.firstName = first;
        this.ssn = social;
    }

    // --- Dynamic Polymorphism: Overridden in derived classes ---
    public abstract double calculateAnnualPayment(boolean hasBonus);
    public abstract String getPaymentDetails(boolean hasBonus);

    // --- Static Polymorphism: Method Overloading ---
    public String getBasicInfo() {
        return "Name: " + firstName + " " + lastName + ", SSN: " + ssn;
    }

    public String getBasicInfo(boolean includeRate) {
        if (includeRate) {
            return getBasicInfo() + ", Monthly Rate: " + currency.format(monthlyRate);
        }
        return getBasicInfo();
    }

    protected String formatCurrency(double amount) {
        return currency.format(amount);
    }
}
