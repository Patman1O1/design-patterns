package design_patterns.structural.composite;

/** Composite: a Bus that can hold other equipment. */
public class Bus extends CompositeEquipment {
    public Bus(String name) { super(name); }

    @Override
    protected double ownPrice() { return 30; }
}
