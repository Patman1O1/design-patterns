package design_patterns.creational.abstract_factory;

import design_patterns.creational.maze.Door;
import design_patterns.creational.maze.DoorNeedingSpell;
import design_patterns.creational.maze.EnchantedRoom;
import design_patterns.creational.maze.Room;
import design_patterns.creational.maze.Spell;

/** ConcreteFactory: produces enchanted rooms and doors that need spells. */
public class EnchantedMazeFactory extends MazeFactory {
    @Override
    public Room makeRoom(int number) { return new EnchantedRoom(number, castSpell()); }

    @Override
    public Door makeDoor(Room room1, Room room2) { return new DoorNeedingSpell(room1, room2); }

    protected Spell castSpell() { return new Spell("open sesame"); }
}
