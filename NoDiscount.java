package discount;

/** Leaves the original total unchanged. */
public class NoDiscount implements DiscountStrategy {
    @Override
    public double apply(double originalTotal) {
        return originalTotal;
    }
}
