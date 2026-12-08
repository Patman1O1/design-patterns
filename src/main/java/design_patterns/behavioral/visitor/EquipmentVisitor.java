package design_patterns.behavioral.visitor;

/** Visitor: one visit operation per ConcreteElement class. */
public interface EquipmentVisitor {
    void visitFloppyDisk(FloppyDisk floppy);

    void visitCard(Card card);

    void visitChassis(Chassis chassis);
}
