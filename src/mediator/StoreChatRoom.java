package mediator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class StoreChatRoom implements StoreChatMediator {

    private final List<Employee> employees = new ArrayList<>();

    @Override
    public void addEmployee(Employee employee) {
        Objects.requireNonNull(employee, "Employee is required");
        if (employees.contains(employee)) {
            throw new IllegalStateException(employee.getName() + " is already in the chat");
        }
        employees.add(employee);
    }

    @Override
    public void sendMessage(String message, Employee sender) {
        Objects.requireNonNull(sender, "Sender is required");
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message is required");
        }
        if (!employees.contains(sender)) {
            throw new IllegalStateException(sender.getName() + " is not a member of the chat");
        }
        for (Employee employee : employees) {
            if (employee != sender) {
                employee.receive(sender.getName() + ": " + message);
            }
        }
    }
}
