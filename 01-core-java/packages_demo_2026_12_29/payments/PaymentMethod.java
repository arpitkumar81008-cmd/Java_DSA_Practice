package payments;

/**
 * Abstract Class = Shared blueprint (IS-A relationship) with BOTH:
 * - Instance fields + constructor + normal methods (shared code)
 * - abstract methods (no body — subclasses MUST override them)
 * Note: You CANNOT do `new PaymentMethod(...)` directly!
 */
public abstract class PaymentMethod {
    protected String accountHolder;

    public PaymentMethod(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    // Concrete method shared by all payment types
    public void printReceipt(double amount) {
        System.out.println("[Receipt] Paid Rs." + amount + " by " + accountHolder);
    }

    // Abstract method: every subclass MUST implement its own payment logic
    public abstract boolean pay(double amount);
}
