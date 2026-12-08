package design_patterns.creational.factory_method;

import design_patterns.creational.maze.BombedWall;
import design_patterns.creational.maze.Room;
import design_patterns.creational.maze.RoomWithABomb;
import design_patterns.creational.maze.Wall;

/** ConcreteCreator: overrides factory methods to return bombed products. */
public class BombedMazeGame extends MazeGame {
    @Override
    protected Wall makeWall() { return new BombedWall(); }

    @Override
    protected Room makeRoom(int n) { return new RoomWithABomb(n); }
}
