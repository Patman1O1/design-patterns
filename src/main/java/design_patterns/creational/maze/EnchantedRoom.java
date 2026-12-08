package design_patterns.creational.maze;

/** A room that holds a spell. */
public class EnchantedRoom extends Room {
    private final Spell spell;

    public EnchantedRoom(int roomNumber, Spell spell) {
        super(roomNumber);
        this.spell = spell;
    }

    public Spell getSpell() { return spell; }

    @Override
    public String enter() { return "Entered enchanted room " + getRoomNumber(); }
}
