package design_patterns.behavioral.template_method;

import java.util.ArrayList;
import java.util.List;

/**
 * AbstractClass: {@link #display()} is the template method. It fixes the order
 * of the steps; subclasses fill in {@link #doDisplay()} and may override hooks.
 */
public abstract class View {
    private final List<String> log = new ArrayList<>();

    public final List<String> display() {
        log.clear();
        setFocus();
        doDisplay();
        resetFocus();
        return List.copyOf(log);
    }

    /** Primitive operation: must be implemented by subclasses. */
    protected abstract void doDisplay();

    /** Hook operations with default behaviour. */
    protected void setFocus() { log("focus set"); }

    protected void resetFocus() { log("focus reset"); }

    protected void log(String entry) { log.add(entry); }
}
