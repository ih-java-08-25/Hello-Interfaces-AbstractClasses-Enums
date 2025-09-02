package abstractclass.notification;

public class EmailNotification extends Notification {
    EmailNotification(String recipient) {
        super(recipient);
    }

    @Override
    public void send(String message) {
        System.out.println("Sending an EMAIL notification to " + getRecipient() + "\n" + message);
    }
}
