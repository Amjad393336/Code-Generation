package AST.Expressions;


import AST.TreeNode;


public class ComparisonExpression extends Expression {
    private TreeNode left;
    private String operator;
    private TreeNode right;

    public ComparisonExpression(TreeNode left, String operator, TreeNode right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public String toString() {
        return "\nComparisonExpression{"+left + " " + operator + " " + right+"\n}";
    }
    @Override
    public String generateCode() {
        String leftCode = (left != null) ? left.generateCode() : "";
        String rightCode = (right != null) ? right.generateCode() : "";
        return leftCode + " " + operator + " " + rightCode;
    }
}
