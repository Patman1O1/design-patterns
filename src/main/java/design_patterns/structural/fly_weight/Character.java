package design_patterns.structural.fly_weight;

/**
 * ConcreteFlyweight: stores only intrinsic state (the character code) and is
 * shared by every occurrence of that character in a document.
 */
public final class Character implements Glyph {
    private final char charCode;

    Character(char charCode) { this.charCode = charCode; }

    public char getCharCode() { return charCode; }

    @Override
    public String draw(GlyphContext context) {
        Font font = context.getFont();
        return charCode + "@" + font.name() + font.size();
    }
}
