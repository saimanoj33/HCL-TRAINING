/**
 * Topic 4: OOP Concepts (Encapsulation, Constructors, this, static, Composition).
 */
class OopConcepts {
    static class BankAccount {
        private static int nextAccountNumber = 1001;

        private final int accountNumber;
        private final String holderName;
        private double balance;

        public BankAccount(String holderName, double initialDeposit) {
            this.accountNumber = nextAccountNumber++;
            this.holderName = holderName;
            this.balance = Math.max(0.0, initialDeposit);
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        public boolean withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                return true;
            }
            return false;
        }

        public int getAccountNumber() {
            return accountNumber;
        }

        public String getHolderName() {
            return holderName;
        }

        public double getBalance() {
            return balance;
        }

        @Override
        public String toString() {
            return String.format("Account#%d[%s, balance=%.2f]", accountNumber, holderName, balance);
        }
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Aarav", 5000);
        BankAccount acc2 = new BankAccount("Meera", 3000);

        acc1.deposit(1500);
        boolean ok = acc2.withdraw(1200);

        System.out.println(acc1);
        System.out.println(acc2 + " | Withdrawal succeeded: " + ok);
    }
}
