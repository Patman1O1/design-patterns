# Composite

**Category:** Structural

> Compose objects into tree structures to represent part-whole hierarchies. Composite lets clients treat individual objects and compositions of objects uniformly.

Source: [`designpatterns.structural.composite`](../../../src/main/java/designpatterns/structural/composite)

```mermaid
classDiagram
    class Equipment {
        <<Component>>
        -name String
        +power()* double
        +netPrice()* double
        +discountPrice()* double
        +add(Equipment)
        +remove(Equipment)
        +children() List~Equipment~
    }
    class FloppyDisk {
        <<Leaf>>
    }
    class Card {
        <<Leaf>>
    }
    class CompositeEquipment {
        <<Composite>>
        -equipment List~Equipment~
        #ownPrice()* double
        +add(Equipment)
        +remove(Equipment)
    }
    class Chassis
    class Cabinet
    class Bus
    Equipment <|-- FloppyDisk
    Equipment <|-- Card
    Equipment <|-- CompositeEquipment
    CompositeEquipment o-- "*" Equipment : children
    CompositeEquipment <|-- Chassis
    CompositeEquipment <|-- Cabinet
    CompositeEquipment <|-- Bus
```

CompositeEquipment sums power and price over its children, so a Cabinet holding a Chassis holding a Bus is priced the same way as a single Card.
