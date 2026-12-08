package designpatterns.creational.abstractfactory;

import designpatterns.creational.maze.BombedWall;
import designpatterns.creational.maze.Room;
import designpatterns.creational.maze.RoomWithABomb;
import designpatterns.creational.maze.Wall;

/** ConcreteFactory: produces rooms with bombs and walls that can be blown up. */
public class BombedMazeFactory extends MazeFactory {
    @Override
    public Wall makeWall() { return new BombedWall(); }

    @Override
    public Room makeRoom(int number) { return new RoomWithABomb(number); }
}
