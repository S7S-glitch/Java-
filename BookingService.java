package service;

import discount.DiscountStrategy;
import exception.PaymentFailedException;
import model.Booking;
import model.BookingItem;
import model.Customer;
import model.Event;
import notification.NotificationChannel;
import payment.Payable;
import payment.Refundable;
import refund.RefundPolicy;
import repository.BookingRepository;

/** Coordinates payment, refunds, storage and notifications. */
public class BookingService {
    private final BookingRepository repository;
    private final RefundPolicy refundPolicy;
    private final NotificationChannel notificationChannel;
    private int counter;

    public BookingService(BookingRepository repository,
                          RefundPolicy refundPolicy,
                          NotificationChannel notificationChannel) {
        this.repository = repository;
        this.refundPolicy = refundPolicy;
        this.notificationChannel = notificationChannel;
        this.counter = 0;
    }

    public Booking createBooking(Customer customer) {
        counter++;
        String id = "B" + counter;
        Booking booking = new Booking(id, customer);
        repository.save(booking);
        return booking;
    }

    public void addItem(String bookingId, Event event, int quantity) {
        Booking booking = repository.findById(bookingId);
        BookingItem item = new BookingItem(event, quantity);
        booking.addItem(item);
    }

    public void applyDiscount(String bookingId, DiscountStrategy discountStrategy) {
        Booking booking = repository.findById(bookingId);
        booking.setDiscount(discountStrategy);
    }

    public double checkout(String bookingId, Payable paymentMethod) throws PaymentFailedException {
        Booking booking = repository.findById(bookingId);
        if (booking.isPaid()) {
            throw new IllegalStateException("Booking " + bookingId + " is already paid.");
        }

        double totalToPay = booking.calculateTotalAfterDiscount();
        if (!Double.isFinite(totalToPay) || totalToPay < 0) {
            throw new IllegalArgumentException("Invalid booking total.");
        }
        boolean accepted = paymentMethod.pay(totalToPay);
        if (!accepted) {
            throw new PaymentFailedException("Payment declined for booking " + bookingId);
        }

        booking.markPaid(totalToPay);

        String recipient = notificationChannel.getRecipient(booking.getCustomer());
        notificationChannel.send(recipient,
                "Booking " + bookingId + " confirmed. Amount paid: " + totalToPay);

        return totalToPay;
    }

    public void cancel(String bookingId, Refundable refundableMethod) {
        Booking booking = repository.findById(bookingId);
        if (!booking.isPaid()) {
            throw new IllegalStateException("Cannot cancel unpaid booking " + bookingId);
        }
        if (booking.isCancelled()) {
            throw new IllegalStateException("Booking " + bookingId + " is already cancelled.");
        }

        double refundAmount = refundPolicy.calculateRefund(booking.getAmountPaid());
        refundableMethod.refund(refundAmount);
        booking.markCancelled();

        String recipient = notificationChannel.getRecipient(booking.getCustomer());
        notificationChannel.send(recipient,
                "Booking " + bookingId + " cancelled. Refunded amount: " + refundAmount);
    }
}
