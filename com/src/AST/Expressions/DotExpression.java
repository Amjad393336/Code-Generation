package AST.Expressions;

import AST.TreeNode;
import AST.Expressions.Expression;


public class DotExpression extends Expression {

    private TreeNode left;
    private TreeNode right;

    public DotExpression(TreeNode left, TreeNode right) {
        this.left = left;
        this.right = right;
    }

    public TreeNode getLeft() {
        return left;
    }

    public TreeNode getRight() {
        return right;
    }

    @Override
    public String toString() {
        return left.toString() + "." + right.toString();
    }
    @Override
    public String generateCode() {
        String leftCode = (left != null) ? left.generateCode() : "";
        String rightCode = (right != null) ? right.generateCode() : "";

        return leftCode + "." + rightCode;
    }
}
