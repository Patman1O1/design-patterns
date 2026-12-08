package designpatterns.creational.singleton;

import designpatterns.creational.maze.Door;
import designpatterns.creational.maze.Maze;
import designpatterns.creational.maze.Room;
import designpatterns.creational.maze.Wall;

/**
 * Singleton: the application needs only one maze factory, accessible globally
 * through {@link #getInstance()}. Uses the initialization-on-demand holder idiom
 * for lazy, thread-safe creation.
 */
public final class MazeFactory {
    private MazeFactory() { }

    private static final class Holder {
        private static final MazeFactory INSTANCE = new MazeFactory();
    }

    public static MazeFactory getInstance() { return Holder.INSTANCE; }

    public Maze makeMaze() { return new Maze(); }

    public Wall makeWall() { return new Wall(); }

    public Room makeRoom(int number) { return new Room(number); }

    public Door makeDoor(Room room1, Room room2) { return new Door(room1, room2); }
}
