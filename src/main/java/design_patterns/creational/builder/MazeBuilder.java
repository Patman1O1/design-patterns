package design_patterns.creational.builder;

import design_patterns.creational.maze.Maze;

/** Builder: an interface for creating the parts of a maze. Default operations do nothing. */
public abstract class MazeBuilder {
    public void buildMaze() { }

    public void buildRoom(int room) { }

    public void buildDoor(int roomFrom, int roomTo) { }

    public Maze getMaze() { return null; }
}
