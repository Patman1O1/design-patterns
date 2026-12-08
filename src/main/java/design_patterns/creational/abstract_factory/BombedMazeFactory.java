package design_patterns.creational.abstract_factory;

import design_patterns.creational.maze.BombedWall;
import design_patterns.creational.maze.Room;
import design_patterns.creational.maze.RoomWithABomb;
import design_patterns.creational.maze.Wall;

/** ConcreteFactory: produces rooms with bombs and walls that can be blown up. */
public class BombedMazeFactory extends MazeFactory {
    @Override
    public Wall makeWall() { return new BombedWall(); }

    @Override
    public Room makeRoom(int number) { return new RoomWithABomb(number); }
}
