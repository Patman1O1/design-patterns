package design_patterns.behavioral.visitor;

/** ConcreteVisitor: totals prices (discount price for floppies, net price otherwise). */
public class PricingVisitor implements EquipmentVisitor {
    private double total;

    public double getTotalPrice() { return total; }

    @Override
    public void visitFloppyDisk(FloppyDisk floppy) { total += floppy.discountPrice(); }

    @Override
    public void visitCard(Card card) { total += card.netPrice(); }

    @Override
    public void visitChassis(Chassis chassis) { total += chassis.discountPrice(); }
}
