package exercise03;

public interface NotificationSubject {
    void subscribe(Notifier observer);

    void unsubscribe(Notifier observer);

    void notifyObservers(String message);
}
