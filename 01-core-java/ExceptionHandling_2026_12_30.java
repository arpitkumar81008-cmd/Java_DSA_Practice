/**
 * Java Session 1.6 — Exception Handling (try-catch-finally, throw vs. throws, Custom Exceptions)
 * Date: 2026-12-30
 */
public class ExceptionHandling_2026_12_30 {

    // Custom CHECKED Exception (extends Exception)
    // Because it is checked, any method that throws it MUST declare `throws InsufficientFundsException`
    static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    static class BankAccount {
        private String owner;
        private double balance;

        public BankAccount(String owner, double balance) {
            this.owner = owner;
            this.balance = balance;
        }

        // TODO 1: Complete withdraw(double amount) so it declares `throws InsufficientFundsException`
        // - If amount <= 0:
        //       throw new IllegalArgumentException("Amount must be positive: " + amount);
        // - If amount > balance:
        //       throw new InsufficientFundsException("Insufficient funds! Tried: " + amount + ", Balance: " + balance);
        // - Otherwise:
        //       balance -= amount;
        //       System.out.println(owner + " withdrew Rs." + amount + " | Remaining: Rs." + balance);
        public void withdraw(double amount) throws InsufficientFundsException {
            // Write your logic here!
            if(amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive: " + amount);
            } else if(amount > balance) {
                throw new InsufficientFundsException("Insufficient funds! Tried: " + amount + ", Balance: " + balance);
            } else {
                balance -= amount;
                System.out.println(owner + " withdrew Rs." + amount + " | Remaining: Rs." + balance);
            }
        }

        public double getBalance() {
            return balance;
        }
    }

    // Helper to test one withdrawal cleanly without crashing the whole program
    static void attemptWithdrawal(BankAccount acc, double amount) {
        // TODO 2: Write a try / catch / catch / finally block:
        // - try: call acc.withdraw(amount);
        // - catch (IllegalArgumentException e): print "[Invalid Input] " + e.getMessage()
        // - catch (InsufficientFundsException e): print "[Bank Error] " + e.getMessage()
        // - finally: print "--- Transaction check finished (Current Balance: Rs." + acc.getBalance() + ") ---\n"
        try {
            acc.withdraw(amount);
        } catch (IllegalArgumentException e) {
            System.out.println("[Invalid Input] " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("[Bank Error] " + e.getMessage());
        } finally {
            System.out.println("--- Transaction check finished (Current Balance: Rs." + acc.getBalance() + ") ---\n");
        }
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Arpit", 2000.0);

        attemptWithdrawal(acc, -100.0); // Should trigger IllegalArgumentException
        attemptWithdrawal(acc, 5000.0); // Should trigger InsufficientFundsException
        attemptWithdrawal(acc, 750.0);  // Should succeed -> Remaining: Rs.1250.0
    }
}
