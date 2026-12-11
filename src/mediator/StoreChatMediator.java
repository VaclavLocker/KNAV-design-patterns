package mediator;

public interface StoreChatMediator {

    void addEmployee(Employee employee);

    void sendMessage(String message, Employee sender);
}
