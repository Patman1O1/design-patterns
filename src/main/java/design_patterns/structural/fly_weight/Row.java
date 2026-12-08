package design_patterns.structural.fly_weight;

import java.util.ArrayList;
import java.util.List;

/** UnsharedConcreteFlyweight: a row of glyphs, drawn with a shared context. */
public class Row implements Glyph {
    private final List<Glyph> children = new ArrayList<>();

    public void insert(Glyph glyph) { children.add(glyph); }

    @Override
    public String draw(GlyphContext context) {
        StringBuilder out = new StringBuilder();
        context.setIndex(0);
        for (Glyph glyph : children) {
            if (!out.isEmpty()) {
                out.append(' ');
            }
            out.append(glyph.draw(context));
            context.next();
        }
        return out.toString();
    }
}
