package payments;

/**
 * TODO 1: Make UpiPayment extend PaymentMethod AND implement Refundable.
 *         Add a private String upiId field and constructor:
 *         public UpiPayment(String accountHolder, String upiId)
 *         (remember super(accountHolder); first!)
 *
 * TODO 2: Implement both required methods with @Override:
 *         - public boolean pay(double amount):
 *             If amount > 0 -> print "Paid Rs." + amount + " via UPI (" + upiId + ")",
 *                              call printReceipt(amount), and return true.
 *             Else -> print "Invalid amount!" and return false.
 *         - public void refund(double amount):
 *             Print "Refunded Rs." + amount + " back to UPI (" + upiId + ")".
 */

public class UpiPayment extends PaymentMethod implements Refundable {
    // Write your code here!
    private String upiId;

    public UpiPayment(String accountHolder, String upiId) {
        super(accountHolder);
        this.upiId = upiId;   
    }

    @Override
    public boolean pay(double amount) {
        if (amount > 0) {
            System.out.println("Paid Rs." + amount + " via UPI (" + upiId + ")");
            printReceipt(amount);
            return true;
        } else {
            System.out.println("Invalid amount!");
            return false;
        }
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunded Rs." + amount + " back to UPI (" + upiId + ")");
    }
}
