# Template Method

**Category:** Behavioral

> Define the skeleton of an algorithm in an operation, deferring some steps to subclasses. Template Method lets subclasses redefine certain steps of an algorithm without changing the algorithm's structure.

Source: [`designpatterns.behavioral.templatemethod`](../../../src/main/java/designpatterns/behavioral/templatemethod)

```mermaid
classDiagram
    class View {
        <<AbstractClass>>
        +display() List~String~
        #doDisplay()*
        #setFocus()
        #resetFocus()
    }
    class TextView {
        <<ConcreteClass>>
        #doDisplay()
    }
    class ImageView {
        <<ConcreteClass>>
        #setFocus()
        #doDisplay()
    }
    View <|-- TextView
    View <|-- ImageView
```

display() is final and always runs setFocus, then doDisplay, then resetFocus. Subclasses must supply doDisplay (a primitive operation) and may override the focus hooks.
