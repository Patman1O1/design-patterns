package design_patterns.structural.bridge;

/** ConcreteImplementor for IBM Presentation Manager. */
public class PMWindowImp implements WindowImp {
    @Override
    public String deviceText(String text, int x, int y) {
        return "GpiCharStringAt(" + x + ", " + y + ", \"" + text + "\")";
    }

    @Override
    public String deviceRect(int x0, int y0, int x1, int y1) {
        return "GpiBox(" + x0 + ", " + y0 + " -> " + x1 + ", " + y1 + ")";
    }
}
