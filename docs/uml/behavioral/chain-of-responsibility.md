# Chain of Responsibility

**Category:** Behavioral

> Avoid coupling the sender of a request to its receiver by giving more than one object a chance to handle the request. Chain the receiving objects and pass the request along the chain until an object handles it.

Source: [`designpatterns.behavioral.chainofresponsibility`](../../../src/main/java/designpatterns/behavioral/chainofresponsibility)

```mermaid
classDiagram
    class HelpHandler {
        <<Handler>>
        -successor HelpHandler
        -topic Topic
        +hasHelp() boolean
        +handleHelp() String
    }
    class Widget {
        <<abstract>>
    }
    class Button {
        +handleHelp() String
    }
    class Dialog {
        -applicationHandler HelpHandler
        +handleHelp() String
    }
    class Application {
        +handleHelp() String
    }
    class Topic {
        <<enumeration>>
        NO_HELP_TOPIC
        PRINT
        PAPER_ORIENTATION
        APPLICATION
    }
    HelpHandler --> HelpHandler : successor
    HelpHandler <|-- Widget
    HelpHandler <|-- Application
    Widget <|-- Button
    Widget <|-- Dialog
    HelpHandler ..> Topic
```

A help request travels Button, then Dialog, then Application, and the first handler that has a topic answers it.
