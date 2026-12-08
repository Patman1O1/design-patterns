package design_patterns.structural.fly_weight;

/** Flyweight: operations take extrinsic state (the context) as a parameter. */
public interface Glyph {
    String draw(GlyphContext context);
}
