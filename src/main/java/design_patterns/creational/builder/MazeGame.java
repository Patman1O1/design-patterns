package design_patterns.creational.builder;

import design_patterns.creational.maze.Maze;

/** Director: drives the construction process through the Builder interface. */
public class MazeGame {
    public Maze createMaze(MazeBuilder builder) {
        builder.buildMaze();
        builder.buildRoom(1);
        builder.buildRoom(2);
        builder.buildDoor(1, 2);
        return builder.getMaze();
    }

    public Maze createComplexMaze(MazeBuilder builder) {
        builder.buildMaze();
        for (int i = 1; i <= 1001; i++) {
            builder.buildRoom(i);
        }
        return builder.getMaze();
    }
}
