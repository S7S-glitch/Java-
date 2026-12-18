package notification;

import model.Customer;

/** Contract for selecting recipients and sending notifications. */
public interface NotificationChannel {
    // The channel chooses the correct contact without type checks in the service.
    String getRecipient(Customer customer);
    void send(String recipient, String message);
}
