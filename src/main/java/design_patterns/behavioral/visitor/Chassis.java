package design_patterns.behavioral.visitor;

import java.util.ArrayList;
import java.util.List;

/** ConcreteElement that is also an object structure: visits its parts first. */
public class Chassis extends Equipment {
    private final List<Equipment> parts = new ArrayList<>();

    public Chassis(String name) { super(name, 50, 45, 0); }

    public void add(Equipment part) { parts.add(part); }

    @Override
    public void accept(EquipmentVisitor visitor) {
        for (Equipment part : parts) {
            part.accept(visitor);
        }
        visitor.visitChassis(this);
    }
}
