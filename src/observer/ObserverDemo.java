package observer;

public class ObserverDemo {

    public static void main(String[] args) {
        PhoneStore store = new PhoneStore();
        StockSubscriber eliska = new EmailCustomer("eliska@example.com");
        StockSubscriber petr = new SmsCustomer("+420 777 123 456");
        store.subscribe(eliska);
        store.subscribe(petr);

        store.receivePhone("iPhone 16 Pro");

        System.out.println();
        store.unsubscribe(petr);
        store.receivePhone("Galaxy S25");

        System.out.println();
        try {
            store.subscribe(new EmailCustomer("eliska@example.com"));
        } catch (IllegalStateException e) {
            System.out.println("Cannot subscribe: " + e.getMessage());
        }
    }
}
