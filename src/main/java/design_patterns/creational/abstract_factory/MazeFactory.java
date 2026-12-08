package design_patterns.creational.abstract_factory;

import design_patterns.creational.maze.Door;
import design_patterns.creational.maze.Maze;
import design_patterns.creational.maze.Room;
import design_patterns.creational.maze.Wall;

/**
 * AbstractFactory (and default ConcreteFactory): declares an operation for each
 * kind of product in the family of maze parts.
 */
public class MazeFactory {
    public Maze makeMaze() { return new Maze(); }

    public Wall makeWall() { return new Wall(); }

    public Room makeRoom(int number) { return new Room(number); }

    public Door makeDoor(Room room1, Room room2) { return new Door(room1, room2); }
}
