package exercise03;

import java.util.HashSet;
import java.util.Set;

public class NotificationCenter implements NotificationSubject {
    private final Set<Notifier> subscribers = new HashSet<>();

    @Override
    public void subscribe(Notifier observer) {
        subscribers.add(observer);
    }

    @Override
    public void unsubscribe(Notifier observer) {
        subscribers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        subscribers.forEach(observer -> observer.sendNotification(message));
    }
}
