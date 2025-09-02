package abstractclass.notification;

public class Main {
    public static void main(String[] args) {
        Notification pushNotification = new PushNotification("USER-123", "PING!");
        Notification emailNotification = new EmailNotification("user@example.org");

        System.out.println("------Push notification--------");
        pushNotification.preview("Welcome");
        pushNotification.send("Welcome friend 😊!!");

        System.out.println("------Email notification--------");
        emailNotification.preview("To whom it may conc..?");
        emailNotification.send("To whom it may concern");
    }
}
