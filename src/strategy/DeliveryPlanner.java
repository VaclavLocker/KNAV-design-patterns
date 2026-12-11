package strategy;

import java.util.Objects;

public final class DeliveryPlanner {

    private DeliveryStrategy strategy;

    public DeliveryPlanner(DeliveryStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(DeliveryStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "Delivery strategy is required");
    }

    public void planDelivery(String model, String city) {
        requireText(model, "Model is required");
        requireText(city, "City is required");
        System.out.println(strategy.planDelivery(model, city));
    }

    private static void requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
    }
}
