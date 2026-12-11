import bridge.BridgeDemo;
import builder.BuilderDemo;
import composite.CompositeDemo;
import facade.FacadeDemo;
import mediator.MediatorDemo;
import observer.ObserverDemo;
import prototype.PrototypeDemo;
import proxy.ProxyDemo;
import strategy.StrategyDemo;
import singleton.SingletonDemo;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Builder ===");
        BuilderDemo.main(args);

        System.out.println("\n=== Singleton ===");
        SingletonDemo.main(args);

        System.out.println("\n=== Prototype ===");
        PrototypeDemo.main(args);

        System.out.println("\n=== Bridge ===");
        BridgeDemo.main(args);

        System.out.println("\n=== Composite ===");
        CompositeDemo.main(args);

        System.out.println("\n=== Facade ===");
        FacadeDemo.main(args);

        System.out.println("\n=== Mediator ===");
        MediatorDemo.main(args);

        System.out.println("\n=== Proxy ===");
        ProxyDemo.main(args);

        System.out.println("\n=== Observer ===");
        ObserverDemo.main(args);

        System.out.println("\n=== Strategy ===");
        StrategyDemo.main(args);
    }
}
