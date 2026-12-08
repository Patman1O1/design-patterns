package design_patterns.structural.composite;

import java.util.Collections;
import java.util.List;

/** Component: declares the interface for leaves and composites. */
public abstract class Equipment {
    private final String name;

    protected Equipment(String name) { this.name = name; }

    public String getName() { return name; }

    public abstract double power();

    public abstract double netPrice();

    public abstract double discountPrice();

    // child management: leaves reject it
    public void add(Equipment equipment) {
        throw new UnsupportedOperationException(name + " cannot contain other equipment");
    }

    public void remove(Equipment equipment) {
        throw new UnsupportedOperationException(name + " cannot contain other equipment");
    }

    public List<Equipment> children() { return Collections.emptyList(); }
}
