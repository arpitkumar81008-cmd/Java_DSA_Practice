package payments;

/**
 * Interface = Pure capability contract (CAN-DO relationship).
 * - A class can implement MULTIPLE interfaces (unlike `extends`, which allows only ONE parent class).
 * - Modern Java (8+) also allows `default` methods with a body!
 */
public interface Refundable {
    void refund(double amount);

    default void printRefundPolicy() {
        System.out.println("[Policy] Refunds are processed within 3-5 business days.");
    }
}
