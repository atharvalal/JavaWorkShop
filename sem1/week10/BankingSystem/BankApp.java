package sem1.week10.BankingSystem;


// BankApp class to test the system
public class BankApp {
    public static void main(String[] args) {
        // Create SavingsAccount object
        SavingsAccount savings = new SavingsAccount("SA001", "John Doe", 10000.0);

        // Create CurrentAccount object
        CurrentAccount current = new CurrentAccount("CA001", "Jane Smith", 15000.0);

        // Display account information
        System.out.println(savings);
        System.out.println("Annual Interest: $" +
                String.format("%.2f", savings.calculateInterest()));
        System.out.println("\n" + "-".repeat(40) + "\n");

        System.out.println(current);
        System.out.println("Annual Interest: $" +
                String.format("%.2f", current.calculateInterest()));
        System.out.println("\n" + "-".repeat(40) + "\n");

        // Demonstrate method overloading with custom rate
        System.out.println("=== Custom Interest Calculation ===");
        double customRate = 6.0;
        System.out.println("Savings Account with " + customRate + "% rate: $" +
                String.format("%.2f", savings.calculateInterest(customRate)));
        System.out.println("Current Account with " + customRate + "% rate: $" +
                String.format("%.2f", current.calculateInterest(customRate)));
    }
}