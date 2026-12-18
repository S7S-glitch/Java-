package model;

import discount.DiscountStrategy;
import discount.NoDiscount;
import java.util.ArrayList;

/** Booking details, totals, discount and lifecycle state. */
public class Booking {
    private final String bookingId;
    private final Customer customer;
    private final ArrayList<BookingItem> items;
    private DiscountStrategy discount;
    private boolean paid;
    private boolean cancelled;
    private double amountPaid;

    public Booking(String bookingId, Customer customer) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.items = new ArrayList<BookingItem>();
        this.discount = new NoDiscount();
        this.paid = false;
        this.cancelled = false;
        this.amountPaid = 0.0;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<BookingItem> getItems() {
        return new ArrayList<BookingItem>(items);
    }

    public void addItem(BookingItem item) {
        ensureEditable();
        if (item == null) {
            throw new IllegalArgumentException("Booking item cannot be null.");
        }
        items.add(item);
    }

    public DiscountStrategy getDiscount() {
        return discount;
    }

    public void setDiscount(DiscountStrategy discount) {
        ensureEditable();
        if (discount == null) {
            throw new IllegalArgumentException("Discount strategy cannot be null.");
        }
        this.discount = discount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void markPaid(double amount) {
        if (paid || cancelled) {
            throw new IllegalStateException("Booking cannot be paid again.");
        }
        if (amount < 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Invalid paid amount.");
        }
        this.amountPaid = amount;
        this.paid = true;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void markCancelled() {
        if (!paid || cancelled) {
            throw new IllegalStateException("Booking cannot be cancelled.");
        }
        this.cancelled = true;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    private void ensureEditable() {
        if (paid || cancelled) {
            throw new IllegalStateException("Cannot change a paid or cancelled booking.");
        }
    }

    public double calculateOriginalTotal() {
        double total = 0.0;
        for (BookingItem item : items) {
            total += item.getEvent().calculateTicketPrice() * item.getQuantity();
        }
        return total;
    }

    public double calculateTotalAfterDiscount() {
        double originalTotal = calculateOriginalTotal();
        double finalTotal = discount.apply(originalTotal);
        return finalTotal < 0.0 ? 0.0 : finalTotal;
    }
}
