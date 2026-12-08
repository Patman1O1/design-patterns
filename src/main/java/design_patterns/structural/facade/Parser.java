package design_patterns.structural.facade;

/**
 * Subsystem class: a recursive-descent parser for
 * expr := term (('+'|'-') term)*, term := factor ('*' factor)*, factor := NUMBER | '(' expr ')'.
 */
public class Parser {
    private Scanner scanner;
    private ProgramNodeBuilder builder;
    private Token current;

    public void parse(Scanner scanner, ProgramNodeBuilder builder) {
        this.scanner = scanner;
        this.builder = builder;
        this.current = scanner.scan();
        ProgramNode node = expr();
        expect(Token.Type.END);
        builder.setRootNode(node);
    }

    private ProgramNode expr() {
        ProgramNode node = term();
        while (current.type() == Token.Type.PLUS || current.type() == Token.Type.MINUS) {
            char op = current.text().charAt(0);
            advance();
            node = builder.newBinaryOp(op, node, term());
        }
        return node;
    }

    private ProgramNode term() {
        ProgramNode node = factor();
        while (current.type() == Token.Type.TIMES) {
            advance();
            node = builder.newBinaryOp('*', node, factor());
        }
        return node;
    }

    private ProgramNode factor() {
        if (current.type() == Token.Type.NUMBER) {
            int value = Integer.parseInt(current.text());
            advance();
            return builder.newNumber(value);
        }
        expect(Token.Type.LPAREN);
        ProgramNode node = expr();
        expect(Token.Type.RPAREN);
        return node;
    }

    private void expect(Token.Type type) {
        if (current.type() != type) {
            throw new IllegalArgumentException("Expected " + type + " but found " + current.type());
        }
        advance();
    }

    private void advance() { current = scanner.scan(); }
}
