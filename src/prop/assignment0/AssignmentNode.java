package prop.assignment0;

import java.util.Map;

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

    // args[0] will always be a map, since BlockNode passes it down
    // that's why unchecked warning is suppressed
    @Override
    @SuppressWarnings("unchecked")
    public Object evaluate(Object[] args) throws Exception {
        Double exprVal = (Double) exprNode.evaluate(args);

        // unpacking map from Blocknode
        Map<String, Double> variables = (Map<String, Double>) args[0];
        variables.put((String) id.value(), exprVal);

        // got some floating point rounding error
        // so I round the exprVal before returning it
        Double shown = exprVal;

        // math.round returns a long, so exprVal * 1e10 must fit in one
        // larger values, infinity and NaN are printed unrounded
        if (Math.abs(exprVal) < 1e8) {
            shown = Math.round(exprVal * 1e10) / 1e10;
        }

        return (String) id.value() + " = " + shown + "\n";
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
