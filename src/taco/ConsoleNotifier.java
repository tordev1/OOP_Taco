package taco;

public class ConsoleNotifier implements OrderObserver {

    @Override
    public void update(String message) {
        System.out.println("[Notification] " + message);
    }
}
