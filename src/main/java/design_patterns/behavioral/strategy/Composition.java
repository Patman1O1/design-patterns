package design_patterns.behavioral.strategy;

import java.util.ArrayList;
import java.util.List;

/** Context: maintains text components and delegates linebreaking to a Compositor. */
public class Composition {
    private Compositor compositor;
    private final int lineWidth;
    private final List<String> components = new ArrayList<>();

    public Composition(Compositor compositor, int lineWidth) {
        this.compositor = compositor;
        this.lineWidth = lineWidth;
    }

    public void setCompositor(Compositor compositor) { this.compositor = compositor; }

    public void add(String word) { components.add(word); }

    /** Lays out the words, using each word's length (plus a space) as its width. */
    public List<String> repair() {
        List<Integer> widths = components.stream().map(w -> w.length() + 1).toList();
        List<Integer> breaks = compositor.compose(widths, lineWidth + 1);
        List<String> lines = new ArrayList<>();
        int start = 0;
        for (int end : breaks) {
            lines.add(String.join(" ", components.subList(start, end)));
            start = end;
        }
        return lines;
    }
}
