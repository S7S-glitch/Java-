package refund;

/** Returns the entire paid amount. */
public class FullRefundPolicy implements RefundPolicy {
    @Override
    public double calculateRefund(double amountPaid) {
        return amountPaid;
    }
}
