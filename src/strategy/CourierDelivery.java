package strategy;

public final class CourierDelivery implements DeliveryStrategy {

    @Override
    public String planDelivery(String model, String city) {
        return "Courier: " + model + " -> central warehouse -> courier depot -> door in " + city
                + ", next business day, 129 CZK";
    }
}
