package design_patterns.creational.builder;

/** ConcreteBuilder: builds nothing, just counts the parts that would be built. */
public class CountingMazeBuilder extends MazeBuilder {
    private int rooms;
    private int doors;

    @Override
    public void buildRoom(int room) { rooms++; }

    @Override
    public void buildDoor(int roomFrom, int roomTo) { doors++; }

    public int getRooms() { return rooms; }

    public int getDoors() { return doors; }
}
