package refund;

/** Contract for calculating refund amounts. */
public interface RefundPolicy {
    double calculateRefund(double amountPaid);
}
