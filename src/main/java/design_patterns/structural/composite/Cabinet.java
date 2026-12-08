package design_patterns.structural.composite;

/** Composite: a Cabinet that can hold other equipment. */
public class Cabinet extends CompositeEquipment {
    public Cabinet(String name) { super(name); }

    @Override
    protected double ownPrice() { return 200; }
}
