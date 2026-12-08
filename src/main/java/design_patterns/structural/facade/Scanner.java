package design_patterns.structural.facade;

/** Subsystem class: turns source text into tokens. */
public class Scanner {
    private final String input;
    private int pos;

    public Scanner(String input) { this.input = input; }

    public Token scan() {
        while (pos < input.length() && Character.isWhitespace(input.charAt(pos))) {
            pos++;
        }
        if (pos >= input.length()) {
            return new Token(Token.Type.END, "");
        }
        char c = input.charAt(pos);
        if (Character.isDigit(c)) {
            int start = pos;
            while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
                pos++;
            }
            return new Token(Token.Type.NUMBER, input.substring(start, pos));
        }
        pos++;
        return switch (c) {
            case '+' -> new Token(Token.Type.PLUS, "+");
            case '-' -> new Token(Token.Type.MINUS, "-");
            case '*' -> new Token(Token.Type.TIMES, "*");
            case '(' -> new Token(Token.Type.LPAREN, "(");
            case ')' -> new Token(Token.Type.RPAREN, ")");
            default -> throw new IllegalArgumentException("Unexpected character '" + c + "'");
        };
    }
}
