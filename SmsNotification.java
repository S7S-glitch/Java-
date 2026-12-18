package notification;

import model.Customer;

/** Simulates SMS notifications. */
public class SmsNotification implements NotificationChannel {
    @Override
    public String getRecipient(Customer customer) {
        return customer.getPhone();
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("[SMS to " + recipient + "]: " + message);
    }
}
