# Decorator

**Category:** Structural

> Attach additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality.

Source: [`designpatterns.structural.decorator`](../../../src/main/java/designpatterns/structural/decorator)

```mermaid
classDiagram
    class VisualComponent {
        <<interface Component>>
        +draw() String
    }
    class TextView {
        <<ConcreteComponent>>
        +draw() String
    }
    class Decorator {
        <<abstract>>
        -component VisualComponent
        +draw() String
    }
    class BorderDecorator {
        -width int
        +draw() String
        -drawBorder() String
    }
    class ScrollDecorator {
        -scrollPosition int
        +scrollTo(int)
        +draw() String
    }
    VisualComponent <|.. TextView
    VisualComponent <|.. Decorator
    Decorator o-- VisualComponent : component
    Decorator <|-- BorderDecorator
    Decorator <|-- ScrollDecorator
```

Decorators implement the same interface as what they wrap, so they can be stacked, e.g. a border around a scrollable TextView.
