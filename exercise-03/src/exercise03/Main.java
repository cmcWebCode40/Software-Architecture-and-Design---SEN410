package exercise03;

public class Main {
    public static void main(String[] args) {
        LegacyNotificationSystem legacySystem = new LegacyNotificationSystem();
        Notifier legacyAdapter = new LegacyNotificationAdapter(legacySystem);

        NotificationCenter center = new NotificationCenter();
        center.subscribe(new EmailNotifier("user@example.com"));
        center.subscribe(new SmsNotifier("+123456789"));
        center.subscribe(legacyAdapter);

        center.notifyObservers("New product launch notification");

        center.unsubscribe(legacyAdapter);
        center.notifyObservers("Reminder: Sale ends tonight");
    }
}
