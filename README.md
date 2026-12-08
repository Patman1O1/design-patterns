# design-patterns

Java 21 implementations of all 23 patterns from *Design Patterns: Elements of Reusable Object-Oriented Software* (Gamma, Helm, Johnson, Vlissides). Each one follows the book's own motivating example (the maze game, the Lexi editor, the TCP connection, and so on). Each has a UML class diagram and a JUnit test.

UML diagrams are written in [Mermaid](https://mermaid.js.org/syntax/classDiagram.html), so GitHub renders them inline. Participant roles from the book (Creator, Product, Invoker, Receiver, ...) appear as `<<stereotypes>>`.

## Build and test

```sh
mvn test
```

## Creational patterns

| Pattern | UML diagram | Source |
|---|---|---|
| Abstract Factory | [docs/uml/creational/abstract-factory.md](docs/uml/creational/abstract-factory.md) | [`designpatterns.creational.abstractfactory`](src/main/java/designpatterns/creational/abstractfactory) |
| Builder | [docs/uml/creational/builder.md](docs/uml/creational/builder.md) | [`designpatterns.creational.builder`](src/main/java/designpatterns/creational/builder) |
| Factory Method | [docs/uml/creational/factory-method.md](docs/uml/creational/factory-method.md) | [`designpatterns.creational.factorymethod`](src/main/java/designpatterns/creational/factorymethod) |
| Prototype | [docs/uml/creational/prototype.md](docs/uml/creational/prototype.md) | [`designpatterns.creational.prototype`](src/main/java/designpatterns/creational/prototype) |
| Singleton | [docs/uml/creational/singleton.md](docs/uml/creational/singleton.md) | [`designpatterns.creational.singleton`](src/main/java/designpatterns/creational/singleton) |

## Structural patterns

| Pattern | UML diagram | Source |
|---|---|---|
| Adapter | [docs/uml/structural/adapter.md](docs/uml/structural/adapter.md) | [`designpatterns.structural.adapter`](src/main/java/designpatterns/structural/adapter) |
| Bridge | [docs/uml/structural/bridge.md](docs/uml/structural/bridge.md) | [`designpatterns.structural.bridge`](src/main/java/designpatterns/structural/bridge) |
| Composite | [docs/uml/structural/composite.md](docs/uml/structural/composite.md) | [`designpatterns.structural.composite`](src/main/java/designpatterns/structural/composite) |
| Decorator | [docs/uml/structural/decorator.md](docs/uml/structural/decorator.md) | [`designpatterns.structural.decorator`](src/main/java/designpatterns/structural/decorator) |
| Facade | [docs/uml/structural/facade.md](docs/uml/structural/facade.md) | [`designpatterns.structural.facade`](src/main/java/designpatterns/structural/facade) |
| Flyweight | [docs/uml/structural/flyweight.md](docs/uml/structural/flyweight.md) | [`designpatterns.structural.flyweight`](src/main/java/designpatterns/structural/flyweight) |
| Proxy | [docs/uml/structural/proxy.md](docs/uml/structural/proxy.md) | [`designpatterns.structural.proxy`](src/main/java/designpatterns/structural/proxy) |

## Behavioral patterns

| Pattern | UML diagram | Source |
|---|---|---|
| Chain of Responsibility | [docs/uml/behavioral/chain-of-responsibility.md](docs/uml/behavioral/chain-of-responsibility.md) | [`designpatterns.behavioral.chainofresponsibility`](src/main/java/designpatterns/behavioral/chainofresponsibility) |
| Command | [docs/uml/behavioral/command.md](docs/uml/behavioral/command.md) | [`designpatterns.behavioral.command`](src/main/java/designpatterns/behavioral/command) |
| Interpreter | [docs/uml/behavioral/interpreter.md](docs/uml/behavioral/interpreter.md) | [`designpatterns.behavioral.interpreter`](src/main/java/designpatterns/behavioral/interpreter) |
| Iterator | [docs/uml/behavioral/iterator.md](docs/uml/behavioral/iterator.md) | [`designpatterns.behavioral.iterator`](src/main/java/designpatterns/behavioral/iterator) |
| Mediator | [docs/uml/behavioral/mediator.md](docs/uml/behavioral/mediator.md) | [`designpatterns.behavioral.mediator`](src/main/java/designpatterns/behavioral/mediator) |
| Memento | [docs/uml/behavioral/memento.md](docs/uml/behavioral/memento.md) | [`designpatterns.behavioral.memento`](src/main/java/designpatterns/behavioral/memento) |
| Observer | [docs/uml/behavioral/observer.md](docs/uml/behavioral/observer.md) | [`designpatterns.behavioral.observer`](src/main/java/designpatterns/behavioral/observer) |
| State | [docs/uml/behavioral/state.md](docs/uml/behavioral/state.md) | [`designpatterns.behavioral.state`](src/main/java/designpatterns/behavioral/state) |
| Strategy | [docs/uml/behavioral/strategy.md](docs/uml/behavioral/strategy.md) | [`designpatterns.behavioral.strategy`](src/main/java/designpatterns/behavioral/strategy) |
| Template Method | [docs/uml/behavioral/template-method.md](docs/uml/behavioral/template-method.md) | [`designpatterns.behavioral.templatemethod`](src/main/java/designpatterns/behavioral/templatemethod) |
| Visitor | [docs/uml/behavioral/visitor.md](docs/uml/behavioral/visitor.md) | [`designpatterns.behavioral.visitor`](src/main/java/designpatterns/behavioral/visitor) |

The creational patterns share the maze model in `designpatterns.creational.maze` (`Maze`, `Room`, `Wall`, `Door` and their enchanted/bombed variants), just as the book's examples do.
