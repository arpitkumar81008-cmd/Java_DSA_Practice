/**
 * Java Session 1.4 — Inheritance (`extends`), `super`, & Runtime Polymorphism (`@Override`)
 * Date: 2026-12-28
 */
public class InheritanceAndPolymorphism_2026_12_28 {

    // ==================== PARENT CLASS ====================
    static class BankAccount {
        protected String owner;
        protected double balance;

        BankAccount(String owner, double balance) {
            this.owner = owner;
            this.balance = balance;
        }

        void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println(owner + " withdrew " + amount + " | New Balance: " + balance);
            } else {
                System.out.println(owner + ": Insufficient funds!");
            }
        }
    }

    // ==================== CHILD CLASS 1 ====================
    static class SavingsAccount extends BankAccount {
        private double interestRate; // e.g., 0.05 for 5%

        // TODO 1: Write constructor SavingsAccount(String owner, double balance, double interestRate)
        // - Call super(owner, balance); as the FIRST line
        // - Assign this.interestRate = interestRate;
        SavingsAccount(String owner, double balance, double interestRate) {
            super(owner, balance);
            this.interestRate = interestRate;
        }


        // TODO 2: Override withdraw(double amount) with @Override
        // - Rule: Must maintain a minimum balance of 500.0!
        // - If amount > 0 && (balance - amount) >= 500.0 -> subtract amount and print new balance
        // - Else -> print: owner + ": Denied! Must keep min balance 500.0"
        @Override
        void withdraw(double amount) {
            if (amount > 0 && (balance - amount) >= 500.0) {
                balance -= amount;
                System.out.println(owner + " withdrew " + amount + " | New Balance: " + balance);
            }
            else {
                System.out.println(owner + ": Denied! Must keep min balance 500.0");
            }
        }


        // TODO 3: Write void addInterest()
        // - Add (balance * interestRate) to balance (you can even call deposit(balance * interestRate)!)
        void addInterest() {
            deposit(balance * interestRate);
        }

    }

    // ==================== CHILD CLASS 2 ====================
    static class CurrentAccount extends BankAccount {
        private double overdraftLimit; // e.g., 2000.0 lets balance go down to -2000.0

        // TODO 4: Write constructor CurrentAccount(String owner, double balance, double overdraftLimit)
        // - Call super(owner, balance); as the FIRST line
        // - Assign this.overdraftLimit = overdraftLimit;
        CurrentAccount(String owner, double balance, double overdraftLimit) {
            super(owner, balance);
            this.overdraftLimit = overdraftLimit;
        }


        // TODO 5: Override withdraw(double amount) with @Override
        // - Rule: Allowed as long as amount > 0 && (balance - amount) >= -overdraftLimit
        // - If allowed -> subtract amount and print new balance
        // - Else -> print: owner + ": Overdraft limit exceeded!"
        @Override
        void withdraw(double amount) {
            if (amount > 0 && (balance - amount) >= -overdraftLimit) {
                balance -= amount;
                System.out.println(owner + " withdrew " + amount + " | New Balance: " + balance);
            }
            else {
                System.out.println(owner + ": Overdraft limit exceeded!");
            }
        }

    }

    public static void main(String[] args) {
        // Uncomment once you complete TODO 1 - TODO 5:

        // Runtime Polymorphism: Parent reference holding Child objects!
         BankAccount[] accounts = {
             new SavingsAccount("Arpit", 2000.0, 0.05),
             new CurrentAccount("Rohan", 1000.0, 2000.0)
         };
        
         System.out.println("--- Trying to withdraw 1800 from each ---");
         for (BankAccount acc : accounts) {
             acc.withdraw(1800.0);
         }
        // Expected:
        //   Arpit: Denied! Must keep min balance 500.0
        //   Rohan withdrew 1800.0 | New Balance: -800.0
        
         SavingsAccount sa = new SavingsAccount("Meera", 1000.0, 0.10);
         sa.addInterest();
         sa.withdraw(600.0); // Balance is 1100.0 -> 1100 - 600 = 500.0 (Allowed!)
    }
}
