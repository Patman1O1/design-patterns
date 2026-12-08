package design_patterns.behavioral.visitor;

/** ConcreteElement. */
public class Card extends Equipment {
    public Card(String name) { super(name, 120, 100, 15); }

    @Override
    public void accept(EquipmentVisitor visitor) { visitor.visitCard(this); }
}
