# Bridge

**Category:** Structural

> Decouple an abstraction from its implementation so that the two can vary independently.

Source: [`designpatterns.structural.bridge`](../../../src/main/java/designpatterns/structural/bridge)

```mermaid
classDiagram
    direction LR
    class Window {
        <<Abstraction>>
        -imp WindowImp
        +drawText(String, int, int) String
        +drawRect(int, int, int, int) String
        +drawContents()* String
    }
    class IconWindow {
        -bitmapName String
        +drawContents() String
    }
    class TransientWindow {
        +drawContents() String
    }
    class WindowImp {
        <<interface Implementor>>
        +deviceText(String, int, int) String
        +deviceRect(int, int, int, int) String
    }
    class XWindowImp
    class PMWindowImp
    Window <|-- IconWindow
    Window <|-- TransientWindow
    Window o-- WindowImp : imp
    WindowImp <|.. XWindowImp
    WindowImp <|.. PMWindowImp
```

Window kinds (icon, transient) and window systems (X, PM) grow as two separate hierarchies joined by the imp reference.
