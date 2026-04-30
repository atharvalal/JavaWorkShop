package sem1.week10.BankingSystem;

    class SavingsAccount extends Account {
        private static final double SAVINGS_INTEREST_RATE = 4.5;

        public SavingsAccount(String accountNo, String holderName, double balance) {
            super(accountNo, holderName, balance);
        }

        // Override calculateInterest()
        @Override
        public double calculateInterest() {
            return super.calculateInterest(SAVINGS_INTEREST_RATE);
        }

        @Override
        public String toString() {
            return "=== Savings Account ===\n" + super.toString() +
                    "\nInterest Rate: " + SAVINGS_INTEREST_RATE + "%";
        }
    }

