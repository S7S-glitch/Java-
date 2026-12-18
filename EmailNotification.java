package notification;

import model.Customer;

/** Simulates email notifications. */
public class EmailNotification implements NotificationChannel {
    @Override
    public String getRecipient(Customer customer) {
        return customer.getEmail();
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("[EMAIL to " + recipient + "]: " + message);
    }
}
