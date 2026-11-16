package prop.assignment0;

import java.io.IOException;

public class Tokenizer implements ITokenizer {
    private Lexeme current = null;
    private Scanner scanner = null;

    @Override
    public void open(String fileName) throws IOException, TokenizerException {
        scanner = new Scanner();
        scanner.open(fileName);
        scanner.moveNext();
        moveNext();
    }

    @Override
    public Lexeme current() {
        return current;
    }

    @Override
    public void moveNext() throws IOException, TokenizerException {
        char currentChar = scanner.current();

        while (Character.isWhitespace(currentChar)) {
            scanner.moveNext();
            currentChar = scanner.current();
        }

        switch (currentChar) {

            case '{':
                current = new Lexeme('{', Token.LEFT_CURLY);
                scanner.moveNext();
                break;

            case '}':
                current = new Lexeme('}', Token.RIGHT_CURLY);
                scanner.moveNext();
                break;

            case '=':
                current = new Lexeme('=', Token.ASSIGN_OP);
                scanner.moveNext();
                break;

            case '+':
                current = new Lexeme('+', Token.ADD_OP);
                scanner.moveNext();
                break;

            case '-':
                current = new Lexeme('-', Token.SUB_OP);
                scanner.moveNext();
                break;

            case '*':
                current = new Lexeme('*', Token.MULT_OP);
                scanner.moveNext();
                break;

            case '/':
                current = new Lexeme('/', Token.DIV_OP);
                scanner.moveNext();
                break;

            case '(':
                current = new Lexeme('(', Token.LEFT_PAREN);
                scanner.moveNext();
                break;

            case ')':
                current = new Lexeme(')', Token.RIGHT_PAREN);
                scanner.moveNext();
                break;
            case ';':
                current = new Lexeme(';', Token.SEMICOLON);
                scanner.moveNext();
                break;
            case Scanner.EOF:
                current = new Lexeme(Scanner.EOF, Token.EOF);
                scanner.moveNext();
                break;

            default:
                // int = (1..9)(0..9)* according to Grammar 2
                if (currentChar >= '1' && currentChar <= '9') {
                    current = readInteger();
                } else if (currentChar >= 'a' && currentChar <= 'z') {
                    current = readIdentifier();
                } else if (currentChar == '0') {
                    throw new TokenizerException("Int can't start with 0");
                } else {
                    throw new TokenizerException("Not a valid token: " + currentChar);
                }
        }
    }

    @Override
    public void close() throws IOException {
        scanner.close();
        scanner = null;
    }

    private Lexeme readInteger() throws IOException {
        StringBuilder sb = new StringBuilder();
        char currentChar = scanner.current();
        while (currentChar >= '0' && currentChar <= '9') {
            sb.append(currentChar);
            scanner.moveNext();
            currentChar = scanner.current();
        }

        return new Lexeme(Double.valueOf(sb.toString()), Token.INT_LIT);
    }

    private Lexeme readIdentifier() throws IOException {
        StringBuilder sb = new StringBuilder();
        char currentChar = scanner.current();
        while (currentChar >= 'a' && currentChar <= 'z') {
            sb.append(currentChar);
            scanner.moveNext();
            currentChar = scanner.current();
        }

        return new Lexeme(sb.toString(), Token.IDENT);

    }
}
