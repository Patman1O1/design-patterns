# Adapter

**Category:** Structural

> Convert the interface of a class into another interface clients expect. Adapter lets classes work together that couldn't otherwise because of incompatible interfaces.

Source: [`designpatterns.structural.adapter`](../../../src/main/java/designpatterns/structural/adapter)

```mermaid
classDiagram
    direction LR
    class Shape {
        <<interface Target>>
        +boundingBox() Point[]
        +createManipulator() Manipulator
    }
    class TextView {
        <<Adaptee>>
        +getOrigin() Point
        +getWidth() int
        +getHeight() int
        +isEmpty() boolean
    }
    class TextShape {
        <<class adapter>>
        +boundingBox() Point[]
        +createManipulator() Manipulator
    }
    class TextShapeObjectAdapter {
        <<object adapter>>
        -text TextView
        +boundingBox() Point[]
        +createManipulator() Manipulator
    }
    class Manipulator {
        <<interface>>
        +drag(int, int) String
    }
    class TextManipulator
    Shape <|.. TextShape
    TextView <|-- TextShape
    Shape <|.. TextShapeObjectAdapter
    TextShapeObjectAdapter o-- TextView : adaptee
    Manipulator <|.. TextManipulator
    Shape ..> Manipulator : creates
```

Both variants from the book: TextShape is a class adapter (inherits TextView), and TextShapeObjectAdapter is an object adapter (wraps a TextView).
