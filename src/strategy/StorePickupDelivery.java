package strategy;

public final class StorePickupDelivery implements DeliveryStrategy {

    @Override
    public String planDelivery(String model, String city) {
        return "Store pickup: " + model + " -> branch store in " + city + ", ready today, free";
    }
}
