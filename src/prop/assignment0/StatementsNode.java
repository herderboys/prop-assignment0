package prop.assignment0;

public class StatementsNode implements INode {
    private final AssignmentNode assignNode;
    private final StatementsNode stmtsNode;

    public StatementsNode(AssignmentNode assignNode, StatementsNode stmtsNode) {
        this.assignNode = assignNode;
        this.stmtsNode = stmtsNode;
    }

    @Override
    public Object evaluate(Object[] args) throws Exception {
        if (assignNode == null) {
            return "";
        }
        return (String)assignNode.evaluate(args) + stmtsNode.evaluate(args);     
    }

    @Override
    public void buildString(StringBuilder builder, int tabs) {
        NodeUtil.line(builder, tabs, "StatementsNode");
        if (assignNode != null) {
            assignNode.buildString(builder, tabs + 1);
        }

        if (stmtsNode != null) {
            stmtsNode.buildString(builder, tabs + 1);
        }
    }
}
