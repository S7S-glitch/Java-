package repository;

import exception.BookingNotFoundException;
import java.util.ArrayList;
import model.Booking;

/** Stores bookings in an ArrayList. */
public class InMemoryBookingRepository implements BookingRepository {
    private final ArrayList<Booking> bookings;

    public InMemoryBookingRepository() {
        this.bookings = new ArrayList<Booking>();
    }

    @Override
    public void save(Booking booking) {
        bookings.add(booking);
    }

    @Override
    public Booking findById(String id) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(id)) {
                return booking;
            }
        }
        throw new BookingNotFoundException("Booking not found with ID: " + id);
    }

    @Override
    public ArrayList<Booking> findAll() {
        return new ArrayList<Booking>(bookings);
    }
}
