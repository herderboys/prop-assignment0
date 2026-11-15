package prop.assignment0;

public class FactorNode implements INode {
    private final Lexeme integer;
    private final Lexeme id;
    private final Lexeme leftParen;
    private final ExpressionNode exprNode;
    private final Lexeme rightParen;

    public FactorNode(Lexeme integer, Lexeme id, Lexeme leftParen,
                        ExpressionNode exprNode, Lexeme rightParen) {

        this.integer = integer;
        this.id = id;
        this.leftParen = leftParen;
        this.exprNode = exprNode;
        this.rightParen = rightParen;
    }

    @Override
    public Object evaluate(Object[] args) throws Exception {
        return null;
    }

    @Override
    public void buildString(StringBuilder builder, int tabs) {
        NodeUtil.line(builder, tabs, "FactorNode");

        if (integer != null) {
            NodeUtil.line(builder, tabs + 1, integer);
        }

        if (id != null) {
            NodeUtil.line(builder, tabs + 1, id);
        }

        if (leftParen != null) {
            NodeUtil.line(builder, tabs + 1, leftParen);
            exprNode.buildString(builder, tabs + 1);
            NodeUtil.line(builder, tabs + 1, rightParen);
        }
    }
}
