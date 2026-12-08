# Abstract Factory

**Category:** Creational

> Provide an interface for creating families of related or dependent objects without specifying their concrete classes.

Source: [`designpatterns.creational.abstractfactory`](../../../src/main/java/designpatterns/creational/abstractfactory)

```mermaid
classDiagram
    direction LR
    class MazeGame {
        +createMaze(MazeFactory) Maze
    }
    class MazeFactory {
        <<AbstractFactory>>
        +makeMaze() Maze
        +makeWall() Wall
        +makeRoom(int) Room
        +makeDoor(Room, Room) Door
    }
    class EnchantedMazeFactory {
        +makeRoom(int) Room
        +makeDoor(Room, Room) Door
        #castSpell() Spell
    }
    class BombedMazeFactory {
        +makeWall() Wall
        +makeRoom(int) Room
    }
    class Room
    class EnchantedRoom
    class RoomWithABomb
    class Door
    class DoorNeedingSpell
    class Wall
    class BombedWall
    MazeGame ..> MazeFactory : uses
    MazeFactory <|-- EnchantedMazeFactory
    MazeFactory <|-- BombedMazeFactory
    Room <|-- EnchantedRoom
    Room <|-- RoomWithABomb
    Door <|-- DoorNeedingSpell
    Wall <|-- BombedWall
    EnchantedMazeFactory ..> EnchantedRoom : creates
    EnchantedMazeFactory ..> DoorNeedingSpell : creates
    BombedMazeFactory ..> RoomWithABomb : creates
    BombedMazeFactory ..> BombedWall : creates
```

MazeFactory is both the AbstractFactory and the default ConcreteFactory, as in the book. MazeGame (the Client) only talks to the MazeFactory interface, so swapping the factory swaps the whole family of maze parts.
