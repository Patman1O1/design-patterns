package design_patterns.behavioral.mediator;

/** ConcreteColleague. */
public class Button extends Widget {
    private boolean enabled;

    public Button(DialogDirector director) { super(director); }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    /** Simulates the user pressing the button. */
    public void press() {
        if (enabled) {
            changed();
        }
    }
}
