package mediator;

import java.util.Objects;

public abstract class Employee {

    private final String name;
    private final StoreChatMediator mediator;

    protected Employee(String name, StoreChatMediator mediator) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        this.name = name;
        this.mediator = Objects.requireNonNull(mediator, "Mediator is required");
    }

    public void send(String message) {
        mediator.sendMessage(message, this);
    }

    public abstract void receive(String message);

    public String getName() {
        return name;
    }
}
