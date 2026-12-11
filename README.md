# KNAV - Design Patterns

Solutions to the design pattern exercises from the [KNAVProject](https://github.com/JakubObornik/KNAVProject/tree/main) course repository.

Each pattern follows the structure required by the assignment, but uses its own example from a phone shop domain instead of the one from the assignment.

## Patterns

### Exercise 1 - Creational patterns

| Pattern | Example | Run |
|---|---|---|
| Builder | Building phones with optional parameters and validation | `builder.BuilderDemo` |
| Singleton | One shared phone warehouse used by the e-shop and the branch store | `singleton.SingletonDemo` |
| Prototype | Copying a configured phone including its installed apps | `prototype.PrototypeDemo` |

### Exercise 2 - Structural patterns

| Pattern | Example | Run |
|---|---|---|
| Bridge | Customer notifications (order confirmation, shipping notice) sent through independent channels (email, SMS) | `bridge.BridgeDemo` |
| Composite | Product catalog where bundles contain products or other bundles and sum their prices | `composite.CompositeDemo` |
| Facade | Placing and cancelling an order through one facade over inventory, payment, shipping and email services | `facade.FacadeDemo` |

### Exercise 3 - Behavioral patterns and Proxy

| Pattern | Example | Run |
|---|---|---|
| Mediator | Store staff chat where employees of the e-shop, branch store and warehouse talk only through the chat room | `mediator.MediatorDemo` |
| Proxy | Caching proxy in front of a supplier database of phone specs, so repeated lookups skip another load | `proxy.ProxyDemo` |

### Exercise 4 - Behavioral patterns

| Pattern | Example | Run |
|---|---|---|
| Observer | Customers subscribe to back-in-stock alerts by email or SMS and the store notifies them when a phone arrives | `observer.ObserverDemo` |
| Strategy | Planning an order delivery by courier, to a pickup point or for store pickup, switchable at runtime | `strategy.StrategyDemo` |

## Running

Requirements: Java 21, no external libraries.

1. Open the project folder in IntelliJ IDEA.
2. Run any of the demo classes above, or `Main` to run all of them in sequence.
