package design_patterns.structural.decorator;

/** ConcreteDecorator: draws a border around the component. */
public class BorderDecorator extends Decorator {
    private final int width;

    public BorderDecorator(VisualComponent component, int width) {
        super(component);
        this.width = width;
    }

    @Override
    public String draw() { return super.draw() + drawBorder(); }

    private String drawBorder() { return " +border(" + width + ")"; }
}
