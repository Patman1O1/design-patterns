package design_patterns.structural.bridge;

/** RefinedAbstraction: a short-lived window such as a dialog. */
public class TransientWindow extends Window {
    public TransientWindow(WindowImp imp) { super(imp); }

    @Override
    public String drawContents() { return drawRect(0, 0, 200, 100); }
}
