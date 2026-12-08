package design_patterns.structural.bridge;

/** Implementor: primitive, platform-specific window operations. */
public interface WindowImp {
    String deviceText(String text, int x, int y);

    String deviceRect(int x0, int y0, int x1, int y1);
}
