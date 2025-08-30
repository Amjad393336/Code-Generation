package AST;

public class ExpressionStatement extends TreeNode {
    private TreeNode expression;

    public ExpressionStatement(TreeNode expression) {
        this.expression = expression;
    }

    public TreeNode getExpression() {
        return expression;
    }

    public void setExpression(TreeNode expression) {
        this.expression = expression;
    }

    @Override
    public String toString() {
        return "\nExpressionStatement{" +
                expression +
                "\n}";
    }

    @Override
    public String generateCode() {
        if (expression != null) {
            return expression.generateCode() + ";";
        } else {
            return ";";
        }
    }
}
