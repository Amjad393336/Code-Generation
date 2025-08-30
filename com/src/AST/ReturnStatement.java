package AST;

public class ReturnStatement extends TreeNode {
    private TreeNode expression; // The expression being returned, if any

    public ReturnStatement(TreeNode expression) {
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
        return "\nReturnStatement{" +
                "\nexpression=" + expression +
                "\n}";
    }
    @Override
    public String generateCode() {
        if (expression != null) {
            return "return " + expression.generateCode() + ";";
        } else {
            return "return;";
        }
    }
}
