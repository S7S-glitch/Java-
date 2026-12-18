package payment;

/** Contract for returning payment. */
public interface Refundable {
    void refund(double amount);
}
