# Visitor

**Category:** Behavioral

> Represent an operation to be performed on the elements of an object structure. Visitor lets you define a new operation without changing the classes of the elements on which it operates.

Source: [`designpatterns.behavioral.visitor`](../../../src/main/java/designpatterns/behavioral/visitor)

```mermaid
classDiagram
    direction LR
    class EquipmentVisitor {
        <<interface Visitor>>
        +visitFloppyDisk(FloppyDisk)
        +visitCard(Card)
        +visitChassis(Chassis)
    }
    class PricingVisitor {
        -total double
        +getTotalPrice() double
    }
    class InventoryVisitor {
        -inventory List~String~
        +getInventory() List~String~
    }
    class Equipment {
        <<Element>>
        +accept(EquipmentVisitor)*
        +netPrice() double
        +discountPrice() double
    }
    class FloppyDisk {
        +accept(EquipmentVisitor)
    }
    class Card {
        +accept(EquipmentVisitor)
    }
    class Chassis {
        -parts List~Equipment~
        +add(Equipment)
        +accept(EquipmentVisitor)
    }
    EquipmentVisitor <|.. PricingVisitor
    EquipmentVisitor <|.. InventoryVisitor
    Equipment <|-- FloppyDisk
    Equipment <|-- Card
    Equipment <|-- Chassis
    Chassis o-- "*" Equipment : parts
    Equipment ..> EquipmentVisitor : accept
```

Pricing and inventory are new operations on the equipment hierarchy, added as visitors without editing the equipment classes. Chassis visits its parts first.
