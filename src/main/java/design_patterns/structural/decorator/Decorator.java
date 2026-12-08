package design_patterns.structural.decorator;

/** Decorator: keeps a reference to a component and forwards requests to it. */
public abstract class Decorator implements VisualComponent {
    private final VisualComponent component;

    protected Decorator(VisualComponent component) { this.component = component; }

    @Override
    public String draw() { return component.draw(); }
}
