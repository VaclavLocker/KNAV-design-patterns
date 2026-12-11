package observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class PhoneStore {

    private final List<StockSubscriber> subscribers = new ArrayList<>();

    public void subscribe(StockSubscriber subscriber) {
        Objects.requireNonNull(subscriber, "Subscriber is required");
        if (subscribers.contains(subscriber)) {
            throw new IllegalStateException(subscriber + " is already subscribed");
        }
        subscribers.add(subscriber);
    }

    public void unsubscribe(StockSubscriber subscriber) {
        Objects.requireNonNull(subscriber, "Subscriber is required");
        if (!subscribers.remove(subscriber)) {
            throw new IllegalStateException(subscriber + " is not subscribed");
        }
    }

    public void receivePhone(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model is required");
        }
        System.out.println("Store received " + model);
        for (StockSubscriber subscriber : subscribers) {
            subscriber.update(model);
        }
    }
}
