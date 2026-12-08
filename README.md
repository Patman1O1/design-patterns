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
| Abstract Factory | [docs/uml/creational/abstract-factory.md](docs/uml/creational/abstract-factory.md) | [`design_patterns`](src/main/java/design_patterns/creational/abstract_factory) |
| Builder | [docs/uml/creational/builder.md](docs/uml/creational/builder.md) | [`design_patterns`](src/main/java/design_patterns/creational/builder) |
| Factory Method | [docs/uml/creational/factory-method.md](docs/uml/creational/factory-method.md) | [`design_patterns`](src/main/java/design_patterns/creational/factory_method) |
| Prototype | [docs/uml/creational/prototype.md](docs/uml/creational/prototype.md) | [`design_patterns`](src/main/java/design_patterns/creational/prototype) |
| Singleton | [docs/uml/creational/singleton.md](docs/uml/creational/singleton.md) | [`design_patterns`](src/main/java/design_patterns/creational/singleton) |

## Structural patterns

| Pattern | UML diagram | Source |
|---|---|---|
| Adapter | [docs/uml/structural/adapter.md](docs/uml/structural/adapter.md) | [`design_patterns`](src/main/java/design_patterns/structural/adapter) |
| Bridge | [docs/uml/structural/bridge.md](docs/uml/structural/bridge.md) | [`design_patterns`](src/main/java/design_patterns/structural/bridge) |
| Composite | [docs/uml/structural/composite.md](docs/uml/structural/composite.md) | [`design_patterns`](src/main/java/design_patterns/structural/composite) |
| Decorator | [docs/uml/structural/decorator.md](docs/uml/structural/decorator.md) | [`design_patterns`](src/main/java/design_patterns/structural/decorator) |
| Facade | [docs/uml/structural/facade.md](docs/uml/structural/facade.md) | [`design_patterns`](src/main/java/design_patterns/structural/facade) |
| Flyweight | [docs/uml/structural/flyweight.md](docs/uml/structural/flyweight.md) | [`design_patterns`](src/main/java/design_patterns/structural/fly_weight) |
| Proxy | [docs/uml/structural/proxy.md](docs/uml/structural/proxy.md) | [`design_patterns`](src/main/java/design_patterns/structural/proxy) |

## Behavioral patterns

| Pattern | UML diagram | Source |
|---|---|---|
| Chain of Responsibility | [docs/uml/behavioral/chain-of-responsibility.md](docs/uml/behavioral/chain-of-responsibility.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/chain_of_responsibility) |
| Command | [docs/uml/behavioral/command.md](docs/uml/behavioral/command.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/command) |
| Interpreter | [docs/uml/behavioral/interpreter.md](docs/uml/behavioral/interpreter.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/interpreter) |
| Iterator | [docs/uml/behavioral/iterator.md](docs/uml/behavioral/iterator.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/iterator) |
| Mediator | [docs/uml/behavioral/mediator.md](docs/uml/behavioral/mediator.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/mediator) |
| Memento | [docs/uml/behavioral/memento.md](docs/uml/behavioral/memento.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/memento) |
| Observer | [docs/uml/behavioral/observer.md](docs/uml/behavioral/observer.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/observer) |
| State | [docs/uml/behavioral/state.md](docs/uml/behavioral/state.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/state) |
| Strategy | [docs/uml/behavioral/strategy.md](docs/uml/behavioral/strategy.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/strategy) |
| Template Method | [docs/uml/behavioral/template-method.md](docs/uml/behavioral/template-method.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/template_method) |
| Visitor | [docs/uml/behavioral/visitor.md](docs/uml/behavioral/visitor.md) | [`design_patterns`](src/main/java/design_patterns/behavioral/visitor) |

The creational patterns share the maze model in `design_patterns` (`Maze`, `Room`, `Wall`, `Door` and their enchanted/bombed variants), just as the book's examples do.
