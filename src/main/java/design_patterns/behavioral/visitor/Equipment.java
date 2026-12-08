package design_patterns.behavioral.visitor;

/** Element: defines accept, which takes a visitor. */
public abstract class Equipment {
    private final String name;
    private final double netPrice;
    private final double discountPrice;
    private final double power;

    protected Equipment(String name, double netPrice, double discountPrice, double power) {
        this.name = name;
        this.netPrice = netPrice;
        this.discountPrice = discountPrice;
        this.power = power;
    }

    public String getName() { return name; }

    public double netPrice() { return netPrice; }

    public double discountPrice() { return discountPrice; }

    public double power() { return power; }

    public abstract void accept(EquipmentVisitor visitor);
}
