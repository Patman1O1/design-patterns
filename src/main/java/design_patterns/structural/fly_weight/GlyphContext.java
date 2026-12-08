package design_patterns.structural.fly_weight;

import java.util.Map;
import java.util.TreeMap;

/**
 * Holds extrinsic state: which font applies at each position in the text.
 * Fonts are stored as runs (start index -> font) rather than per character.
 */
public class GlyphContext {
    private final TreeMap<Integer, Font> fontRuns = new TreeMap<>();
    private int index;

    public GlyphContext(Font defaultFont) { fontRuns.put(0, defaultFont); }

    public void next() { index++; }

    public void setIndex(int index) { this.index = index; }

    /** Sets the font from {@code start} onwards. */
    public void setFont(int start, Font font) { fontRuns.put(start, font); }

    public Font getFont() {
        Map.Entry<Integer, Font> run = fontRuns.floorEntry(index);
        return run.getValue();
    }
}
