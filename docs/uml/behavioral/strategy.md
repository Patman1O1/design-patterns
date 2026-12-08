# Strategy

**Category:** Behavioral

> Define a family of algorithms, encapsulate each one, and make them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

Source: [`designpatterns.behavioral.strategy`](../../../src/main/java/designpatterns/behavioral/strategy)

```mermaid
classDiagram
    direction LR
    class Composition {
        <<Context>>
        -compositor Compositor
        -lineWidth int
        +setCompositor(Compositor)
        +add(String)
        +repair() List~String~
    }
    class Compositor {
        <<interface Strategy>>
        +compose(List~Integer~, int) List~Integer~
    }
    class SimpleCompositor {
        +compose(List~Integer~, int) List~Integer~
    }
    class TeXCompositor {
        +compose(List~Integer~, int) List~Integer~
    }
    class ArrayCompositor {
        -interval int
        +compose(List~Integer~, int) List~Integer~
    }
    Composition o-- Compositor : compositor
    Compositor <|.. SimpleCompositor
    Compositor <|.. TeXCompositor
    Compositor <|.. ArrayCompositor
```

Three linebreaking algorithms from the book. SimpleCompositor is greedy, TeXCompositor optimises the whole paragraph, and ArrayCompositor uses a fixed number of items per line. Composition can switch between them at runtime.
