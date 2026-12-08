package designpatterns.creational.factorymethod;

import designpatterns.creational.maze.BombedWall;
import designpatterns.creational.maze.Room;
import designpatterns.creational.maze.RoomWithABomb;
import designpatterns.creational.maze.Wall;

/** ConcreteCreator: overrides factory methods to return bombed products. */
public class BombedMazeGame extends MazeGame {
    @Override
    protected Wall makeWall() { return new BombedWall(); }

    @Override
    protected Room makeRoom(int n) { return new RoomWithABomb(n); }
}
