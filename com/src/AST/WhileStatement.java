package AST;

public class WhileStatement extends TreeNode {
    private TreeNode condition; // The condition of the while loop
    private Block block;       // The block of statements to execute

    public WhileStatement(TreeNode condition, Block block) {
        this.condition = condition;
        this.block = block;
    }

    public TreeNode getCondition() {
        return condition;
    }

    public void setCondition(TreeNode condition) {
        this.condition = condition;
    }

    public Block getBlock() {
        return block;
    }

    public void setBlock(Block block) {
        this.block = block;
    }

    @Override
    public String toString() {
        return "\nWhileStatement{" +
                "\ncondition=" + condition +
                "\nblock=" + block +
                "\n}";
    }
    @Override
    public String generateCode() {
        String conditionCode = (condition != null) ? condition.generateCode() : "true";
        String blockCode = (block != null) ? block.generateCode() : "{}";
        return "while (" + conditionCode + ") " + blockCode;
    }
}
