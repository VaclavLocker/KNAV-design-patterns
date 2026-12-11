package strategy;

public class StrategyDemo {

    public static void main(String[] args) {
        DeliveryPlanner planner = new DeliveryPlanner(new CourierDelivery());
        planner.planDelivery("iPhone 16 Pro", "Pardubice");

        planner.setStrategy(new PickupPointDelivery());
        planner.planDelivery("iPhone 16 Pro", "Pardubice");

        planner.setStrategy(new StorePickupDelivery());
        planner.planDelivery("iPhone 16 Pro", "Pardubice");
    }
}
