package prop.assignment0;

import java.io.IOException;

public class Parser implements IParser {
    private ITokenizer tokenizer = null;
    private Token currentToken;

    @Override
    public void open(String fileName) throws IOException, TokenizerException {
        tokenizer = new Tokenizer();
        tokenizer.open(fileName);
        currentToken = tokenizer.current().token();

    }

    @Override
    public INode parse() throws IOException, TokenizerException, ParserException {
        INode root = parseBlock();
        expect(Token.EOF);
        return root;
    }

    @Override
    public void close() throws IOException {
        tokenizer.close();
        tokenizer = null;
    }

    // block = '{' , stmts , '}' ;
    private BlockNode parseBlock() throws IOException, TokenizerException, ParserException {
        Lexeme leftCurly = expect(Token.LEFT_CURLY);
        StatementsNode stmtsNode = parseStatements();
        Lexeme rightCurly = expect(Token.RIGHT_CURLY);
        return new BlockNode(leftCurly, stmtsNode, rightCurly);
    }

    // stmts = [ assign , stmts ] ;
    private StatementsNode parseStatements() throws IOException, TokenizerException, ParserException {
        if (currentToken == Token.IDENT) {
            AssignmentNode assignNode = parseAssignment();
            StatementsNode stmtsNode = parseStatements();

            return new StatementsNode(assignNode, stmtsNode);
        }

        return new StatementsNode(null, null);
    }

    // assign = id , '=' , expr , ';' ;
    private AssignmentNode parseAssignment() throws IOException, TokenizerException, ParserException {
        Lexeme id = expect(Token.IDENT);
        Lexeme assignOperator = expect(Token.ASSIGN_OP);
        ExpressionNode exprNode = parseExpression();
        Lexeme semiColon = expect(Token.SEMICOLON);

        return new AssignmentNode(id, assignOperator, exprNode, semiColon);
    }

    // expr = term , [ ( '+' | '-' ) , expr ] ;
    private ExpressionNode parseExpression() throws IOException, TokenizerException, ParserException {
        TermNode termNode = parseTerm();

        if (currentToken == Token.ADD_OP || currentToken == Token.SUB_OP) {
            Lexeme operator = tokenizer.current();
            advance();
            ExpressionNode exprNode = parseExpression();
            return new ExpressionNode(termNode, operator, exprNode);
        }
        return new ExpressionNode(termNode, null, null);
    }

    // term = factor , [ ( '*' | '/' ) , term ] ;
    private TermNode parseTerm() throws IOException, TokenizerException, ParserException {
        FactorNode factorNode = parseFactor();

        if (currentToken == Token.MULT_OP || currentToken == Token.DIV_OP) {
            Lexeme operator = tokenizer.current();
            advance();
            TermNode termNode = parseTerm();
            return new TermNode(factorNode, operator, termNode);
        }

        return new TermNode(factorNode, null, null);
    }

    // factor = int | id | '(' , expr , ')' ;
    private FactorNode parseFactor() throws IOException, TokenizerException, ParserException {
        switch (currentToken) {

            case Token.INT_LIT:
                Lexeme integer = tokenizer.current();
                advance();
                return new FactorNode(integer, null, null, null, null);

            case Token.IDENT:
                Lexeme id = tokenizer.current();
                advance();
                return new FactorNode(null, id, null, null, null);

            case Token.LEFT_PAREN:
                Lexeme leftParen = tokenizer.current();
                advance();
                ExpressionNode exprNode = parseExpression();
                Lexeme rightParen = expect(Token.RIGHT_PAREN);
                return new FactorNode(null, null, leftParen, exprNode, rightParen);

            default:
                throw new ParserException("Expected '" + Token.INT_LIT + "', '" +
                        Token.IDENT + "', '" + Token.LEFT_PAREN +
                        "' but found '" + currentToken + "'");
        }
    }

    private void advance() throws IOException, TokenizerException, ParserException {
        tokenizer.moveNext();
        currentToken = tokenizer.current().token();
    }

    private Lexeme expect(Token expected) throws IOException, TokenizerException, ParserException {
        if (currentToken != expected) {
            throw new ParserException("Expected " + "'" + expected + "'" + " but found " + "'" + currentToken + "'");
        }
        Lexeme ret = tokenizer.current();
        advance();

        return ret;
    }
}
