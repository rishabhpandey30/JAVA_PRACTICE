/**
 * Polymorphism.java
 * Demonstrates runtime polymorphism (method overriding and dynamic method dispatch).
 */
class Notification {
    void send(String recipient, String message) {
        System.out.println("Sending generic notification to " + recipient + ": " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    void send(String recipient, String message) {
        System.out.println("[EMAIL] To: " + recipient + " | Body: " + message);
    }
}

class SmsNotification extends Notification {
    @Override
    void send(String recipient, String message) {
        System.out.println("[SMS] To: " + recipient + " | Text: " + message);
    }
}

public class Polymorphism {
    public static void notifyAllChannels(Notification[] channels, String recipient, String message) {
        for (Notification channel : channels) {
            channel.send(recipient, message);
        }
    }

    public static void main(String[] args) {
        Notification[] channels = {
            new EmailNotification(),
            new SmsNotification()
        };

        notifyAllChannels(channels, "candidate@example.com", "Your interview is scheduled at 10:00 AM.");
    }
}
