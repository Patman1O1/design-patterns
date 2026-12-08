package design_patterns.structural.composite;

/** Composite: a Chassis that can hold other equipment. */
public class Chassis extends CompositeEquipment {
    public Chassis(String name) { super(name); }

    @Override
    protected double ownPrice() { return 50; }
}
