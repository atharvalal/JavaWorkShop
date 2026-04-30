package sem1.week10.BankingSystem;

public class Account {

        private String accountNo;
        private String holderName;
        private double balance;

        // Constructor
        public Account(String accountNo, String holderName, double balance) {
            this.accountNo = accountNo;
            this.holderName = holderName;
            this.balance = balance;
        }

        // Getters
        public String getAccountNo() {
            return accountNo;
        }

        public String getHolderName() {
            return holderName;
        }

        public double getBalance() {
            return balance;
        }

        // Setters
        public void setAccountNo(String accountNo) {
            this.accountNo = accountNo;
        }

        public void setHolderName(String holderName) {
            this.holderName = holderName;
        }

        public void setBalance(double balance) {
            this.balance = balance;
        }
    public String toString() {
        return "Account No: " + accountNo +
                "\nHolder Name: " + holderName +
                "\nBalance: $" + String.format("%.2f", balance);
    }

    // Base calculateInterest method
    public double calculateInterest() {
        return 0.0; // Base implementation
    }

    // Overloaded calculateInterest with custom rate
    public double calculateInterest(double rate) {
        return balance * rate / 100;
    }
}


