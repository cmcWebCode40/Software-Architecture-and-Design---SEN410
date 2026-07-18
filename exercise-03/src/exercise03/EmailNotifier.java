package exercise03;

public class EmailNotifier implements Notifier {
    private final String address;

    public EmailNotifier(String address) {
        this.address = address;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Email to " + address + ": " + message);
    }
}
