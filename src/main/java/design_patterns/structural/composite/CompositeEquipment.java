package design_patterns.structural.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Composite: stores children and implements operations by delegating to them. */
public abstract class CompositeEquipment extends Equipment {
    private final List<Equipment> equipment = new ArrayList<>();

    protected CompositeEquipment(String name) { super(name); }

    /** The cost of the container itself, excluding its children. */
    protected abstract double ownPrice();

    @Override
    public double power() { return equipment.stream().mapToDouble(Equipment::power).sum(); }

    @Override
    public double netPrice() {
        return ownPrice() + equipment.stream().mapToDouble(Equipment::netPrice).sum();
    }

    @Override
    public double discountPrice() {
        return ownPrice() + equipment.stream().mapToDouble(Equipment::discountPrice).sum();
    }

    @Override
    public void add(Equipment e) { equipment.add(e); }

    @Override
    public void remove(Equipment e) { equipment.remove(e); }

    @Override
    public List<Equipment> children() { return Collections.unmodifiableList(equipment); }
}
