package AST.Expressions;

import AST.TreeNode;


public class OperatorExpression extends Expression {
    private TreeNode left;
    private String operator;
    private TreeNode right;

    public OperatorExpression(TreeNode left, String operator, TreeNode right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public String toString() {
        return "OperatorExpression{"+left + " " + operator + " " + right+"}";
    }
    @Override
    public String generateCode() {
        String leftCode = (left != null) ? left.generateCode() : "";
        String rightCode = (right != null) ? right.generateCode() : "";
        return leftCode + " " + operator + " " + rightCode;
    }
}
