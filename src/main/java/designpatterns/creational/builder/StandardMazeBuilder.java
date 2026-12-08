package designpatterns.creational.builder;

import designpatterns.creational.maze.Direction;
import designpatterns.creational.maze.Door;
import designpatterns.creational.maze.Maze;
import designpatterns.creational.maze.MapSite;
import designpatterns.creational.maze.Room;
import designpatterns.creational.maze.Wall;

/** ConcreteBuilder: assembles a real Maze. */
public class StandardMazeBuilder extends MazeBuilder {
    private Maze currentMaze;

    @Override
    public void buildMaze() { currentMaze = new Maze(); }

    @Override
    public void buildRoom(int number) {
        if (currentMaze.roomNo(number) == null) {
            Room room = new Room(number);
            currentMaze.addRoom(room);
            for (Direction d : Direction.values()) {
                room.setSide(d, new Wall());
            }
        }
    }

    @Override
    public void buildDoor(int n1, int n2) {
        Room r1 = currentMaze.roomNo(n1);
        Room r2 = currentMaze.roomNo(n2);
        Door door = new Door(r1, r2);
        r1.setSide(commonWall(r1, r2), door);
        r2.setSide(commonWall(r2, r1), door);
    }

    @Override
    public Maze getMaze() { return currentMaze; }

    /** Pick a wall of {@code from} that is still a plain wall. */
    private Direction commonWall(Room from, Room to) {
        for (Direction d : Direction.values()) {
            MapSite side = from.getSide(d);
            if (side instanceof Wall) {
                return d;
            }
        }
        throw new IllegalStateException("Room " + from.getRoomNumber() + " has no free wall");
    }
}
