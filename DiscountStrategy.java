package discount;

/** Contract for discount calculation. */
public interface DiscountStrategy {
    double apply(double originalTotal);
}
