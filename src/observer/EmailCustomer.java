package observer;

public record EmailCustomer(String email) implements StockSubscriber {

    public EmailCustomer {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
    }

    @Override
    public void update(String model) {
        System.out.println("  Email to " + email + ": " + model + " is back in stock");
    }
}
