package design_patterns.creational.maze;

import java.util.EnumMap;
import java.util.Map;

/** A room in the maze. Each of its four sides is another MapSite. */
public class Room implements MapSite, Cloneable {
    private int roomNumber;
    private Map<Direction, MapSite> sides = new EnumMap<>(Direction.class);

    public Room() { }

    public Room(int roomNumber) { this.roomNumber = roomNumber; }

    public int getRoomNumber() { return roomNumber; }

    /** Used by prototypes to re-initialize a cloned room. */
    public void initialize(int roomNumber) { this.roomNumber = roomNumber; }

    public MapSite getSide(Direction direction) { return sides.get(direction); }

    public void setSide(Direction direction, MapSite site) { sides.put(direction, site); }

    @Override
    public String enter() { return "Entered room " + roomNumber; }

    @Override
    public Room clone() {
        try {
            Room copy = (Room) super.clone();
            copy.sides = new EnumMap<>(Direction.class);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
