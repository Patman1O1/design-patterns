# Builder

**Category:** Creational

> Separate the construction of a complex object from its representation so that the same construction process can create different representations.

Source: [`designpatterns.creational.builder`](../../../src/main/java/designpatterns/creational/builder)

```mermaid
classDiagram
    direction LR
    class MazeGame {
        <<Director>>
        +createMaze(MazeBuilder) Maze
        +createComplexMaze(MazeBuilder) Maze
    }
    class MazeBuilder {
        <<abstract>>
        +buildMaze()
        +buildRoom(int)
        +buildDoor(int, int)
        +getMaze() Maze
    }
    class StandardMazeBuilder {
        -currentMaze Maze
        +buildMaze()
        +buildRoom(int)
        +buildDoor(int, int)
        +getMaze() Maze
        -commonWall(Room, Room) Direction
    }
    class CountingMazeBuilder {
        -rooms int
        -doors int
        +getRooms() int
        +getDoors() int
    }
    class Maze {
        <<Product>>
    }
    MazeGame o-- MazeBuilder : builder
    MazeBuilder <|-- StandardMazeBuilder
    MazeBuilder <|-- CountingMazeBuilder
    StandardMazeBuilder ..> Maze : builds
```

The same Director steps (createMaze) yield a real Maze from StandardMazeBuilder or just room/door counts from CountingMazeBuilder.
