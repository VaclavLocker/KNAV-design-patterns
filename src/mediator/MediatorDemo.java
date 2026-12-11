package mediator;

public class MediatorDemo {

    public static void main(String[] args) {
        StoreChatMediator chat = new StoreChatRoom();
        Employee eshop = new StoreEmployee("Eliška (e-shop)", chat);
        Employee branch = new StoreEmployee("Petr (branch store)", chat);
        Employee warehouse = new StoreEmployee("Jana (warehouse)", chat);
        chat.addEmployee(eshop);
        chat.addEmployee(branch);
        chat.addEmployee(warehouse);

        branch.send("We just sold the last iPhone 16 Pro, please restock.");

        System.out.println();
        warehouse.send("Five pieces will arrive tomorrow morning.");

        System.out.println();
        Employee visitor = new StoreEmployee("Tomáš (visitor)", chat);
        try {
            visitor.send("Any discounts today?");
        } catch (IllegalStateException e) {
            System.out.println("Cannot send: " + e.getMessage());
        }
    }
}
