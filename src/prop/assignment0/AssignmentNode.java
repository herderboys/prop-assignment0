package prop.assignment0;

public class AssignmentNode implements INode {
    private final Lexeme id;
    private final Lexeme assignOperator;
    private final ExpressionNode exprNode;
    private final Lexeme semiColon;

    public AssignmentNode(Lexeme id, Lexeme assignOperator, ExpressionNode exprNode, Lexeme semiColon) {
        this.id = id;
        this.assignOperator = assignOperator;
        this.exprNode = exprNode;
        this.semiColon = semiColon;

    }

    @Override
    public Object evaluate(Object[] args) throws Exception {
        return null;
    }

    @Override
    public void buildString(StringBuilder builder, int tabs) {
        NodeUtil.line(builder, tabs, "AssignmentNode");
        NodeUtil.line(builder, tabs + 1, id);
        NodeUtil.line(builder, tabs + 1, assignOperator);
        exprNode.buildString(builder, tabs + 1);
        NodeUtil.line(builder, tabs + 1, semiColon);
    }
}
