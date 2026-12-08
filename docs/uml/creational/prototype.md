# Prototype

**Category:** Creational

> Specify the kinds of objects to create using a prototypical instance, and create new objects by copying this prototype.

Source: [`designpatterns.creational.prototype`](../../../src/main/java/designpatterns/creational/prototype)

```mermaid
classDiagram
    direction LR
    class MazeFactory {
        +makeMaze() Maze
        +makeWall() Wall
        +makeRoom(int) Room
        +makeDoor(Room, Room) Door
    }
    class MazePrototypeFactory {
        -prototypeMaze Maze
        -prototypeWall Wall
        -prototypeRoom Room
        -prototypeDoor Door
        +makeRoom(int) Room
        +makeDoor(Room, Room) Door
    }
    class Cloneable {
        <<interface>>
    }
    class Room {
        <<Prototype>>
        +clone() Room
        +initialize(int)
    }
    class Door {
        <<Prototype>>
        +clone() Door
        +initialize(Room, Room)
    }
    class Wall {
        <<Prototype>>
        +clone() Wall
    }
    class RoomWithABomb {
        +clone() RoomWithABomb
    }
    class BombedWall {
        +clone() BombedWall
    }
    MazeFactory <|-- MazePrototypeFactory
    MazePrototypeFactory o-- Room : prototype
    MazePrototypeFactory o-- Door : prototype
    MazePrototypeFactory o-- Wall : prototype
    Cloneable <|.. Room
    Cloneable <|.. Door
    Cloneable <|.. Wall
    Room <|-- RoomWithABomb
    Wall <|-- BombedWall
```

Configure MazePrototypeFactory with a RoomWithABomb and BombedWall and it builds a bombed maze, with no new factory subclass needed.
