package design_patterns.structural.bridge;

/** Abstraction: holds a reference to an Implementor and forwards requests to it. */
public abstract class Window {
    private final WindowImp imp;

    protected Window(WindowImp imp) { this.imp = imp; }

    protected WindowImp getImp() { return imp; }

    public String drawText(String text, int x, int y) { return imp.deviceText(text, x, y); }

    public String drawRect(int x0, int y0, int x1, int y1) { return imp.deviceRect(x0, y0, x1, y1); }

    public abstract String drawContents();
}
