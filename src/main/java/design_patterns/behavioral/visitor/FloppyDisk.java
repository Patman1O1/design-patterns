package design_patterns.behavioral.visitor;

/** ConcreteElement. */
public class FloppyDisk extends Equipment {
    public FloppyDisk(String name) { super(name, 20, 18, 5); }

    @Override
    public void accept(EquipmentVisitor visitor) { visitor.visitFloppyDisk(this); }
}
