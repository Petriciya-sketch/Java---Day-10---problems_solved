
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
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
    EmailNotification(EmailNotification obj) {
        super(obj.recipient, obj.message);
        this.subject = obj.subject;
        this.attachment = obj.attachment;
    }

    @Override
    void send() {
        System.out.println("\n--- EMAIL ---");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSNotification(SMSNotification obj) {
        super(obj.recipient, obj.message);
        this.phoneNumber = obj.phoneNumber;
        this.characterLimit = obj.characterLimit;
    }

    @Override
    void send() {
        System.out.println("\n--- SMS ---");

        String smsMessage = message;

        if (smsMessage.length() > characterLimit) {
            smsMessage = smsMessage.substring(0, characterLimit);
        }

        System.out.println("Recipient: " + recipient);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Message: " + smsMessage);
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
    PushNotification(PushNotification obj) {
        super(obj.recipient, obj.message);
        this.deviceId = obj.deviceId;
        this.priority = obj.priority;
    }

    @Override
    void send() {
        System.out.println("\n--- PUSH NOTIFICATION ---");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class Main9 {
    public static void main(String[] args) {

        String msg = "Your order has been successfully delivered. Thank you!";

        EmailNotification email =
            new EmailNotification("Linsha", msg,
                                  "Order Update", true);

        SMSNotification sms =
            new SMSNotification("Linsha", msg,
                                "9876543210", 25);

        PushNotification push =
            new PushNotification("Linsha", msg,
                                 "DEVICE101", "High");

        // Resend as copies
        EmailNotification emailCopy =
            new EmailNotification(email);

        SMSNotification smsCopy =
            new SMSNotification(sms);

        PushNotification pushCopy =
            new PushNotification(push);

        // Send all three notifications
        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
