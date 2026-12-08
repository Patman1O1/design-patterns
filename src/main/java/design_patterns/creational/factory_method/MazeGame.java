package design_patterns.creational.factory_method;

import design_patterns.creational.maze.Direction;
import design_patterns.creational.maze.Door;
import design_patterns.creational.maze.Maze;
import design_patterns.creational.maze.Room;
import design_patterns.creational.maze.Wall;

/**
 * Creator: createMaze is written in terms of factory methods that
 * subclasses override to change the products.
 */
public class MazeGame {
    public Maze createMaze() {
        Maze maze = makeMaze();
        Room r1 = makeRoom(1);
        Room r2 = makeRoom(2);
        Door door = makeDoor(r1, r2);

        maze.addRoom(r1);
        maze.addRoom(r2);

        r1.setSide(Direction.NORTH, makeWall());
        r1.setSide(Direction.EAST, door);
        r1.setSide(Direction.SOUTH, makeWall());
        r1.setSide(Direction.WEST, makeWall());

        r2.setSide(Direction.NORTH, makeWall());
        r2.setSide(Direction.EAST, makeWall());
        r2.setSide(Direction.SOUTH, makeWall());
        r2.setSide(Direction.WEST, door);
        return maze;
    }

    // factory methods
    protected Maze makeMaze() { return new Maze(); }

    protected Room makeRoom(int n) { return new Room(n); }

    protected Wall makeWall() { return new Wall(); }

    protected Door makeDoor(Room r1, Room r2) { return new Door(r1, r2); }
}
