package payment;

/** Contract for accepting a payment. */
public interface Payable {
    boolean pay(double amount);
}
