package AST.Expressions;

import AST.TreeNode;
import AST.Expressions.Expression;


public class AssignmentExpression extends Expression {
    private TreeNode left;
    private TreeNode right;

    public AssignmentExpression(TreeNode left, TreeNode right) {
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
        return "\nAssignmentExpression{"+ left + " = " + right+"\n}";
    }
    @Override
    public String generateCode() {
        String leftCode = (left != null) ? left.generateCode().trim() : "";
        String rightCode = (right != null) ? right.generateCode().trim() : "";
        return leftCode + " = " + rightCode;
    }
}
