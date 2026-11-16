package prop.assignment0;

import java.util.Map;
import java.util.HashMap;

public class BlockNode implements INode {
    private final Lexeme leftCurly;
    private final StatementsNode statementsNode;
    private final Lexeme rightCurly;

    public BlockNode(Lexeme leftCurly, StatementsNode statementsNode, Lexeme rightCurly) {
        this.leftCurly = leftCurly;
        this.statementsNode = statementsNode;
        this.rightCurly = rightCurly;
    }

    @Override
    public Object evaluate(Object[] args) throws Exception {
        Map<String, Double> variables = new HashMap<>();
        Object[] context = new Object[] { variables };

        return statementsNode.evaluate(context);
    }

    @Override
    public void buildString(StringBuilder builder, int tabs) {
        NodeUtil.line(builder, tabs, "BlockNode");
        NodeUtil.line(builder, tabs, leftCurly);

        if (statementsNode != null) {
            statementsNode.buildString(builder, tabs + 1);

        }
        NodeUtil.line(builder, tabs, rightCurly);
    }
}
