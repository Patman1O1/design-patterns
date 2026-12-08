package designpatterns.behavioral.templatemethod;

/** ConcreteClass. */
public class TextView extends View {
    private final String text;

    public TextView(String text) { this.text = text; }

    @Override
    protected void doDisplay() { log("draw text: " + text); }
}
