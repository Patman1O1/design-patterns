package design_patterns.structural.composite;

/** Leaf. */
public class FloppyDisk extends Equipment {
    public FloppyDisk(String name) { super(name); }

    @Override
    public double power() { return 5; }

    @Override
    public double netPrice() { return 20; }

    @Override
    public double discountPrice() { return 18; }
}
