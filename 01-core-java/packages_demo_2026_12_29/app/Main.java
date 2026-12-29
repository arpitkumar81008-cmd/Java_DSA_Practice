package app;

// TODO 3: Import the classes/interfaces from the `payments` package!
// (e.g., import payments.PaymentMethod; import payments.Refundable; import payments.UpiPayment;)
import payments.PaymentMethod;
import payments.Refundable;
import payments.UpiPayment;

public class Main {
    public static void main(String[] args) {
        // Uncomment once TODO 1, TODO 2, and TODO 3 are done:

        // Notice: Cannot do `new PaymentMethod("Arpit")` because it is abstract!
        PaymentMethod pm = new UpiPayment("Arpit", "arpit@upi");
        pm.pay(499.0);
        pm.pay(-10.0);
        
        Refundable ref = new UpiPayment("Arpit", "arpit@upi");
        ref.printRefundPolicy();
        ref.refund(499.0);
    }
}
