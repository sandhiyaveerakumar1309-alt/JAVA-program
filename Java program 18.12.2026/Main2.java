
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        subject = e.subject;
        attachment = e.attachment;
    }

    void send() {
        System.out.println("Email sent to: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {
        super(recipient, message);
        this.phone = phone;
        this.limit = limit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        phone = s.phone;
        limit = s.limit;
    }

    void send() {
        String msg = message;

        if (msg.length() > limit) {
            msg = msg.substring(0, limit);
        }

        System.out.println("SMS sent to: " + phone);
        System.out.println("Message: " + msg);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        deviceId = p.deviceId;
        priority = p.priority;
    }

    void send() {
        System.out.println("Push sent to: " + deviceId);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }
}

class Main2{
    public static void main(String[] args) {

        String msg = "Welcome! Your appointment is confirmed.";

        EmailNotification e =
            new EmailNotification("Arun", msg, "Appointment", true);

        SMSNotification s =
            new SMSNotification("Arun", msg, "9876543210", 20);

        PushNotification p =
            new PushNotification("Arun", msg, "DEV101", "High");

        // Sending through all three channels
        System.out.println("EMAIL:");
        e.send();

        System.out.println("\nSMS:");
        s.send();

        System.out.println("\nPUSH NOTIFICATION:");
        p.send();

        // Creating copies
        EmailNotification e2 = new EmailNotification(e);
        SMSNotification s2 = new SMSNotification(s);
        PushNotification p2 = new PushNotification(p);
    }
}
