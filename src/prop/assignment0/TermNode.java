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
        Double result = (Double) factorNode.evaluate(args);
        TermNode current = this;

        // looping instead of recursing because of left associativity
        while (current.operator != null) {
            TermNode next = current.termNode;
            Double value = (Double) next.factorNode.evaluate(args);

            if (current.operator.token() == Token.MULT_OP) {
                result *= value;

            } else {
                result /= value;
            }
            current = next;
        }
        return result;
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
