package exercise03;

public class SmsNotifier implements Notifier {
    private final String phoneNumber;

    public SmsNotifier(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS to " + phoneNumber + ": " + message);
    }
}
