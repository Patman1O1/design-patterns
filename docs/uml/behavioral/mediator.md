# Mediator

**Category:** Behavioral

> Define an object that encapsulates how a set of objects interact. Mediator promotes loose coupling by keeping objects from referring to each other explicitly, and it lets you vary their interaction independently.

Source: [`designpatterns.behavioral.mediator`](../../../src/main/java/designpatterns/behavioral/mediator)

```mermaid
classDiagram
    direction LR
    class DialogDirector {
        <<Mediator>>
        +showDialog()
        +widgetChanged(Widget)*
        #createWidgets()*
    }
    class FontDialogDirector {
        <<ConcreteMediator>>
        -fontList ListBox
        -fontName EntryField
        -ok Button
        -cancel Button
        +widgetChanged(Widget)
    }
    class Widget {
        <<Colleague>>
        -director DialogDirector
        +changed()
    }
    class ListBox {
        +getSelection() String
        +setList(List)
    }
    class EntryField {
        +getText() String
        +setText(String)
    }
    class Button {
        +setEnabled(boolean)
        +press()
    }
    DialogDirector <|-- FontDialogDirector
    Widget --> DialogDirector : director
    Widget <|-- ListBox
    Widget <|-- EntryField
    Widget <|-- Button
    FontDialogDirector --> ListBox
    FontDialogDirector --> EntryField
    FontDialogDirector --> Button
```

Widgets only call changed(). FontDialogDirector decides that picking a font fills the entry field and enables OK, so widgets never reference each other.
