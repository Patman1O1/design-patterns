package design_patterns.structural.facade;

/** A lexical token produced by the Scanner. */
public record Token(Type type, String text) {
    public enum Type { NUMBER, PLUS, MINUS, TIMES, LPAREN, RPAREN, END }
}
