package prop.assignment0;

public class ExpressionNode implements INode {
    private final TermNode termNode;
    private final Lexeme operator;
    private final ExpressionNode exprNode;

    public ExpressionNode(TermNode termNode, Lexeme operator, ExpressionNode exprNode) {
        this.termNode = termNode;
        this.operator = operator;
        this.exprNode = exprNode;
    }

    @Override
    public Object evaluate(Object[] args) throws Exception {
        if (operator == null) {
            return termNode.evaluate(args);
        }
        return null;
    }

    @Override
    public void buildString(StringBuilder builder, int tabs) {
        NodeUtil.line(builder, tabs, "ExpressionNode");
        termNode.buildString(builder, tabs + 1);

        if (operator != null) {
            NodeUtil.line(builder, tabs + 1, operator);
            exprNode.buildString(builder, tabs + 1);
        }
    }
}
