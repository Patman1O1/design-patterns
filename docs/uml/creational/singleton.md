# Singleton

**Category:** Creational

> Ensure a class only has one instance, and provide a global point of access to it.

Source: [`designpatterns.creational.singleton`](../../../src/main/java/designpatterns/creational/singleton)

```mermaid
classDiagram
    class MazeFactory {
        <<Singleton>>
        -MazeFactory()
        +getInstance()$ MazeFactory
        +makeMaze() Maze
        +makeWall() Wall
        +makeRoom(int) Room
        +makeDoor(Room, Room) Door
    }
    class Holder {
        -INSTANCE$ MazeFactory
    }
    MazeFactory *-- Holder : nested
    Holder --> MazeFactory : INSTANCE
```

The private constructor blocks outside instantiation. The nested Holder class gives lazy, thread-safe creation without locking.
