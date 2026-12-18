package refund;

/** Returns half of the paid amount. */
public class HalfRefundPolicy implements RefundPolicy {
    @Override
    public double calculateRefund(double amountPaid) {
        return amountPaid * 0.5;
    }
}
