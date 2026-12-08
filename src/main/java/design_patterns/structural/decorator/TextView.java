package design_patterns.structural.decorator;

/** ConcreteComponent. */
public class TextView implements VisualComponent {
    private final String text;

    public TextView(String text) { this.text = text; }

    @Override
    public String draw() { return "TextView[" + text + "]"; }
}
