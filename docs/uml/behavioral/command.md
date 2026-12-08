# Command

**Category:** Behavioral

> Encapsulate a request as an object, thereby letting you parameterize clients with different requests, queue or log requests, and support undoable operations.

Source: [`designpatterns.behavioral.command`](../../../src/main/java/designpatterns/behavioral/command)

```mermaid
classDiagram
    direction LR
    class MenuItem {
        <<Invoker>>
        -command Command
        +clicked()
    }
    class Command {
        <<interface>>
        +execute()
        +unexecute()
        +isReversible() boolean
    }
    class PasteCommand {
        -document Document
        -clipboard String
        +execute()
        +unexecute()
    }
    class SimpleCommand {
        -action Runnable
        +execute()
    }
    class MacroCommand {
        -commands List~Command~
        +add(Command)
        +execute()
        +unexecute()
    }
    class Document {
        <<Receiver>>
        +insert(int, String)
        +delete(int, int)
    }
    class CommandHistory {
        +record(Command)
        +undo() boolean
        +redo() boolean
    }
    MenuItem o-- Command
    MenuItem --> CommandHistory
    Command <|.. PasteCommand
    Command <|.. SimpleCommand
    Command <|.. MacroCommand
    MacroCommand o-- "*" Command
    PasteCommand --> Document : receiver
    CommandHistory o-- "*" Command
```

MenuItem just calls execute(). Reversible commands are recorded in CommandHistory for undo/redo. MacroCommand composes commands and undoes them in reverse order.
