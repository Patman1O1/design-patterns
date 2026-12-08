package design_patterns.creational.maze;

import java.util.LinkedHashMap;
import java.util.Map;

/** A collection of rooms. */
public class Maze implements Cloneable {
    private Map<Integer, Room> rooms = new LinkedHashMap<>();

    public void addRoom(Room room) { rooms.put(room.getRoomNumber(), room); }

    public Room roomNo(int number) { return rooms.get(number); }

    public int roomCount() { return rooms.size(); }

    @Override
    public Maze clone() {
        try {
            Maze copy = (Maze) super.clone();
            copy.rooms = new LinkedHashMap<>();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
