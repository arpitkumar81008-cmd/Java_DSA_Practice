/**
 * Java Session 1.3 — Classes, Constructors, `this`, & `static` in JVM Memory
 * Date: 2026-12-27
 */
public class ConstructorsAndStatic_2026_12_27 {

    static class BankAccount {
        // Shared across ALL BankAccount objects (Class-level)
        static String bankName = "Java National Bank";
        static int totalAccounts = 0;
        static int nextAccountNumber = 1001;

        // Unique to EACH BankAccount object (Instance-level)
        String owner;
        int accountNumber;
        double balance;

        // TODO 1: Write a 2-parameter constructor: BankAccount(String owner, double balance)
        // - Assign this.owner and this.balance
        // - Assign this.accountNumber = nextAccountNumber++ (auto-increment ID!)
        // - Increment totalAccounts++
        BankAccount(String owner, double balance) {
            this.owner = owner;
            this.balance = balance;
            this.accountNumber = nextAccountNumber++;
            totalAccounts++;
        }

        // TODO 2: Write a 1-parameter constructor: BankAccount(String owner)
        // - Use constructor chaining: call this(owner, 0.0); so you don't duplicate code!
        BankAccount(String owner) {
            this(owner, 0.0);
        }


        // TODO 3: Write an instance method void deposit(double amount)
        // - Only add to this.balance if amount > 0
        void deposit(double amount) {
            if (amount > 0) {
                this.balance += amount;
            }
        }


        // TODO 4: Write a static method static int getTotalAccounts()
        // - Return totalAccounts
        static int getTotalAccounts() {
            return totalAccounts;
        }


        void printSummary() {
            System.out.println("[" + bankName + "] #" + accountNumber + " | " + owner + " | Balance: " + balance);
        }
    }

    public static void main(String[] args) {
        // Notice: We can call a static method BEFORE creating any BankAccount object!
        // Uncomment lines below once you finish TODO 1 - TODO 4:

        System.out.println("Accounts before creation: " + BankAccount.getTotalAccounts()); // Expected: 0
        
        BankAccount acc1 = new BankAccount("Arpit", 5000.0);
        BankAccount acc2 = new BankAccount("Rohan"); // Uses 1-arg constructor -> balance 0.0
        acc2.deposit(1500.0);
        acc2.deposit(-200.0); // Should be ignored
        
        acc1.printSummary(); // Expected: [Java National Bank] #1001 | Arpit | Balance: 5000.0
        acc2.printSummary(); // Expected: [Java National Bank] #1002 | Rohan | Balance: 1500.0
        System.out.println("Total accounts created: " + BankAccount.getTotalAccounts()); // Expected: 2
    }
}
