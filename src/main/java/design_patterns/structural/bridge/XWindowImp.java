package design_patterns.structural.bridge;

/** ConcreteImplementor for the X Window System. */
public class XWindowImp implements WindowImp {
    @Override
    public String deviceText(String text, int x, int y) {
        return "XDrawString(\"" + text + "\", " + x + ", " + y + ")";
    }

    @Override
    public String deviceRect(int x0, int y0, int x1, int y1) {
        return "XDrawRectangle(" + x0 + ", " + y0 + ", " + (x1 - x0) + ", " + (y1 - y0) + ")";
    }
}
