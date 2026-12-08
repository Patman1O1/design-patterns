package design_patterns.structural.decorator;

/** ConcreteDecorator: adds scrolling state and behaviour. */
public class ScrollDecorator extends Decorator {
    private int scrollPosition;

    public ScrollDecorator(VisualComponent component) { super(component); }

    public void scrollTo(int position) { this.scrollPosition = position; }

    @Override
    public String draw() { return super.draw() + " +scroll(" + scrollPosition + ")"; }
}
