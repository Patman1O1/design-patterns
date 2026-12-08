# Factory Method

**Category:** Creational

> Define an interface for creating an object, but let subclasses decide which class to instantiate. Factory Method lets a class defer instantiation to subclasses.

Source: [`designpatterns.creational.factorymethod`](../../../src/main/java/designpatterns/creational/factorymethod)

```mermaid
classDiagram
    direction LR
    class MazeGame {
        <<Creator>>
        +createMaze() Maze
        #makeMaze() Maze
        #makeRoom(int) Room
        #makeWall() Wall
        #makeDoor(Room, Room) Door
    }
    class BombedMazeGame {
        <<ConcreteCreator>>
        #makeRoom(int) Room
        #makeWall() Wall
    }
    class EnchantedMazeGame {
        <<ConcreteCreator>>
        #makeRoom(int) Room
        #makeDoor(Room, Room) Door
        #castSpell() Spell
    }
    class Room {
        <<Product>>
    }
    class RoomWithABomb
    class EnchantedRoom
    MazeGame <|-- BombedMazeGame
    MazeGame <|-- EnchantedMazeGame
    Room <|-- RoomWithABomb
    Room <|-- EnchantedRoom
    MazeGame ..> Room : creates
    BombedMazeGame ..> RoomWithABomb : creates
    EnchantedMazeGame ..> EnchantedRoom : creates
```

createMaze() is written against the factory methods; subclasses override them to change which products get built.
