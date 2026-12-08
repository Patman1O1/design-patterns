package designpatterns.creational.abstractfactory;

import designpatterns.creational.maze.Door;
import designpatterns.creational.maze.DoorNeedingSpell;
import designpatterns.creational.maze.EnchantedRoom;
import designpatterns.creational.maze.Room;
import designpatterns.creational.maze.Spell;

/** ConcreteFactory: produces enchanted rooms and doors that need spells. */
public class EnchantedMazeFactory extends MazeFactory {
    @Override
    public Room makeRoom(int number) { return new EnchantedRoom(number, castSpell()); }

    @Override
    public Door makeDoor(Room room1, Room room2) { return new DoorNeedingSpell(room1, room2); }

    protected Spell castSpell() { return new Spell("open sesame"); }
}
