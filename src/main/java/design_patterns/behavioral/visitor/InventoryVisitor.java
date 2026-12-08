package design_patterns.behavioral.visitor;

import java.util.ArrayList;
import java.util.List;

/** ConcreteVisitor: builds an inventory of every piece of equipment. */
public class InventoryVisitor implements EquipmentVisitor {
    private final List<String> inventory = new ArrayList<>();

    public List<String> getInventory() { return List.copyOf(inventory); }

    @Override
    public void visitFloppyDisk(FloppyDisk floppy) { inventory.add("FloppyDisk: " + floppy.getName()); }

    @Override
    public void visitCard(Card card) { inventory.add("Card: " + card.getName()); }

    @Override
    public void visitChassis(Chassis chassis) { inventory.add("Chassis: " + chassis.getName()); }
}
