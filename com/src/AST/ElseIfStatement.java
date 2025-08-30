package AST;

import AST.Expressions.Expression;

public class ElseIfStatement extends TreeNode {
    private TreeNode condition; // The condition for the elseif
    private Block block; // The block to execute if the condition is true

    public ElseIfStatement(TreeNode condition, Block block) {
        this.condition = condition;
        this.block = block;
    }

    public TreeNode getCondition() {
        return condition;
    }

    public Block getBlock() {
        return block;
    }

    @Override
    public String toString() {
        return "\nElseIfStatement{" +
                condition +
                block +
               "\n}";
    }

    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();
        sb.append("else if (").append(condition.generateCode()).append(") ");
        sb.append(block.generateCode());
        return sb.toString();
    }
}
