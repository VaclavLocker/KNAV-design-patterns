package mediator;

public final class StoreEmployee extends Employee {

    public StoreEmployee(String name, StoreChatMediator mediator) {
        super(name, mediator);
    }

    @Override
    public void receive(String message) {
        System.out.println(getName() + " received: " + message);
    }
}
