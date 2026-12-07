package taco;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Order {

    private Taco taco;
    private OrderStatus status = OrderStatus.IN_PROGRESS;
    private final List<OrderObserver> observers = new ArrayList<>();
    private final Deque<Command> history = new ArrayDeque<>();

    public Taco getTaco() {
        return taco;
    }

    public void setTaco(Taco taco) {
        if (status != OrderStatus.IN_PROGRESS || taco == null) {
            return;
        }
        this.taco = taco;
        notifyObservers("Your order has been updated: " + taco);
    }

    public void addObserver(OrderObserver o) {
        if (o != null && !observers.contains(o)) {
            observers.add(o);
        }
    }

    public void removeObserver(OrderObserver o) {
        observers.remove(o);
    }

    private void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(message);
        }
    }

    public boolean hasTopping(ToppingType type) {
        Taco current = taco;
        while (current instanceof ToppingDecorator) {
            ToppingDecorator topping = (ToppingDecorator) current;
            if (topping.getType() == type) {
                return true;
            }
            current = topping.getWrappedTaco();
        }
        return false;
    }

    public void executeCommand(Command c) {
        if (status != OrderStatus.IN_PROGRESS) {
            notifyObservers("Sorry, this order can no longer be changed.");
            return;
        }
        if (c.execute()) {
            history.push(c);
        } else {
            notifyObservers("Sorry, this topping cannot be added. Each topping can be added only once, "
                    + "and salsa cannot be combined with jalapenos.");
        }
    }

    public boolean undoLast() {
        if (status != OrderStatus.IN_PROGRESS || history.isEmpty()) {
            return false;
        }
        Command last = history.pop();
        last.undo();
        notifyObservers("The last topping has been removed.");
        return true;
    }

    public double getTotal() {
        return taco == null ? 0 : taco.getPrice();
    }

    public boolean checkout(PaymentMethod payment) {
        if (taco == null || status != OrderStatus.IN_PROGRESS || payment == null) {
            notifyObservers("Sorry, this order cannot be paid for.");
            return false;
        }
        if (payment.pay(getTotal())) {
            status = OrderStatus.PLACED;
            history.clear();
            notifyObservers("Thank you! Your order has been placed and paid by "
                    + payment.getName().toLowerCase() + ": " + taco);
            return true;
        }
        notifyObservers("The payment was not successful, so your order has not been placed yet.");
        return false;
    }

    public void cancel() {
        if (status != OrderStatus.IN_PROGRESS) {
            return;
        }
        status = OrderStatus.CANCELLED;
        history.clear();
        notifyObservers("Your order has been cancelled. We hope to see you again soon.");
    }
}
