package abstractclass.notification;

// normal parent classes can be instantiated (we can create an obj.)

// a class that cannot be instantiated, that has attribues, constructor, methods
// and can also have abstract methods
public abstract class Notification {
    private String recipient;

    Notification(String recipient) {
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public void preview(String message) {
        System.out.println("To: " + recipient + "\n" + "Preview: " + message);
    }

    // the classes that extend this abstr. class will have to tell me the HOW (the logic)
    public abstract void send(String message);
}

/*
public abstract class AbstractClassName {
    // attributes
    // constructor
    // methods
    public abstract returnType methodName(paramType paramName);
}*/
