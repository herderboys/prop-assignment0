package prop.assignment0;

import java.util.Map;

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

    @SuppressWarnings("unchecked")
    @Override
    public Object evaluate(Object[] args) throws Exception {
        if (integer != null) {
            return integer.value();
        }

        Map<String, Double> variables = (Map<String, Double>) args[0];

        if (id != null) {
            return variables.getOrDefault(id.value(), 0.0);
        }

        if (leftParen != null) {
            return exprNode.evaluate(args);
        }

        throw new IllegalStateException("Factor is not valid");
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
