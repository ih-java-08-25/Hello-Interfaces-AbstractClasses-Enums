package abstractclass.notification;

public class PushNotification extends Notification {
    private String sound;

    PushNotification(String recipient, String sound) {
        super(recipient);
        this.sound = sound;
    }

    public String getSound() {
        return sound;
    }

    public void setSound(String sound) {
        this.sound = sound;
    }

    @Override
    public void send(String message) {
        System.out.println(sound + " Sending PUSH notification to " + getRecipient() + "\n" + message);
    }
}
