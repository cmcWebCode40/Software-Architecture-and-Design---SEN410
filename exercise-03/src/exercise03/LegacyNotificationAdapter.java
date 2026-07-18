package exercise03;

public class LegacyNotificationAdapter implements Notifier {
    private final LegacyNotificationSystem legacySystem;

    public LegacyNotificationAdapter(LegacyNotificationSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public void sendNotification(String message) {
        legacySystem.sendOldNotification(message);
    }
}
