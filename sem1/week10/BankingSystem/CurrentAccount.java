package sem1.week10.BankingSystem;

public class CurrentAccount extends Account {
    private static final double CURRENT_INTEREST_RATE = 2.0;

    public CurrentAccount(String accountNo, String holderName, double balance) {
        super(accountNo, holderName, balance);
    }

    // Override calculateInterest()
    @Override
    public double calculateInterest() {
        return super.calculateInterest(CURRENT_INTEREST_RATE);
    }

    @Override
    public String toString() {
        return "=== Current Account ===\n" + super.toString() +
                "\nInterest Rate: " + CURRENT_INTEREST_RATE + "%";
    }
}