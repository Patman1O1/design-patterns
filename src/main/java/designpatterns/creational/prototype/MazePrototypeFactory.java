package designpatterns.creational.prototype;

import designpatterns.creational.abstractfactory.MazeFactory;
import designpatterns.creational.maze.Door;
import designpatterns.creational.maze.Maze;
import designpatterns.creational.maze.Room;
import designpatterns.creational.maze.Wall;

/**
 * Client of the prototypes: a MazeFactory that is configured with prototypical
 * maze parts and creates new parts by cloning them.
 */
public class MazePrototypeFactory extends MazeFactory {
    private final Maze prototypeMaze;
    private final Room prototypeRoom;
    private final Wall prototypeWall;
    private final Door prototypeDoor;

    public MazePrototypeFactory(Maze maze, Wall wall, Room room, Door door) {
        this.prototypeMaze = maze;
        this.prototypeWall = wall;
        this.prototypeRoom = room;
        this.prototypeDoor = door;
    }

    @Override
    public Maze makeMaze() { return prototypeMaze.clone(); }

    @Override
    public Wall makeWall() { return prototypeWall.clone(); }

    @Override
    public Room makeRoom(int number) {
        Room room = prototypeRoom.clone();
        room.initialize(number);
        return room;
    }

    @Override
    public Door makeDoor(Room r1, Room r2) {
        Door door = prototypeDoor.clone();
        door.initialize(r1, r2);
        return door;
    }
}
