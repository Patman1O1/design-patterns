package design_patterns.creational.maze;

/** A door that can only be opened with a spell. */
public class DoorNeedingSpell extends Door {
    public DoorNeedingSpell(Room room1, Room room2) { super(room1, room2); }

    @Override
    public String enter() { return isOpen() ? super.enter() : "This door needs a spell"; }
}
