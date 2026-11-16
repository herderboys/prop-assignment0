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
        Double result = (Double) termNode.evaluate(args);
        ExpressionNode current = this;

        // looping instead of recursing because of left associativity
        while (current.operator != null) {
            ExpressionNode next = current.exprNode;
            Double value = (Double) next.termNode.evaluate(args);

            if (current.operator.token() == Token.ADD_OP) {
                result += value;

            } else {
                result -= value;
            }
            current = next;
        }
        return result;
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
