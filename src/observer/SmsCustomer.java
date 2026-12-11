package observer;

public record SmsCustomer(String phoneNumber) implements StockSubscriber {

    public SmsCustomer {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number is required");
        }
    }

    @Override
    public void update(String model) {
        System.out.println("  SMS to " + phoneNumber + ": " + model + " is back in stock");
    }
}
