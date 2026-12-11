package strategy;

public final class PickupPointDelivery implements DeliveryStrategy {

    @Override
    public String planDelivery(String model, String city) {
        return "Pickup point: " + model + " -> central warehouse -> pickup point in " + city
                + ", in 2 business days, 69 CZK";
    }
}
