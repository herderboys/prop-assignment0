package prop.assignment0;

public class TermNode implements INode {
    private final FactorNode factorNode;
    private final Lexeme operator;
    private final TermNode termNode;

    public TermNode(FactorNode factorNode, Lexeme operator, TermNode termNode) {
        this.factorNode = factorNode;
        this.operator = operator;
        this.termNode = termNode;
    }

    @Override
    public Object evaluate(Object[] args) throws Exception {
        if (operator == null) {
            return factorNode.evaluate(args);
        }
        return null;
    }

    @Override
    public void buildString(StringBuilder builder, int tabs) {
        NodeUtil.line(builder, tabs, "TermNode");
        factorNode.buildString(builder, tabs + 1);

        if (operator != null) {
            NodeUtil.line(builder, tabs + 1, operator);
            termNode.buildString(builder, tabs + 1);
        }
    }

}
