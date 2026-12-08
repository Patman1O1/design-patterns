package design_patterns.structural.composite;

/** Leaf. */
public class Card extends Equipment {
    public Card(String name) { super(name); }

    @Override
    public double power() { return 15; }

    @Override
    public double netPrice() { return 120; }

    @Override
    public double discountPrice() { return 100; }
}
