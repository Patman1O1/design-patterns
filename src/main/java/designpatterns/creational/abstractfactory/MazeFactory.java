package designpatterns.creational.abstractfactory;

import designpatterns.creational.maze.Door;
import designpatterns.creational.maze.Maze;
import designpatterns.creational.maze.Room;
import designpatterns.creational.maze.Wall;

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
