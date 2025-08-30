package AST;

public class ForStatement extends TreeNode {
    private TreeNode initializer; // Initialization (variable declaration or expression)
    private TreeNode condition;   // Condition expression
    private TreeNode increment;   // Increment expression
    private Block block;         // Loop body

    public ForStatement(TreeNode initializer, TreeNode condition, TreeNode increment, Block block) {
        this.initializer = initializer;
        this.condition = condition;
        this.increment = increment;
        this.block = block;
    }

    public TreeNode getInitializer() {
        return initializer;
    }

    public void setInitializer(TreeNode initializer) {
        this.initializer = initializer;
    }

    public TreeNode getCondition() {
        return condition;
    }

    public void setCondition(TreeNode condition) {
        this.condition = condition;
    }

    public TreeNode getIncrement() {
        return increment;
    }

    public void setIncrement(TreeNode increment) {
        this.increment = increment;
    }

    public Block getBlock() {
        return block;
    }

    public void setBlock(Block block) {
        this.block = block;
    }

    @Override
    public String toString() {
        return "\nForStatement{" +
               initializer +
               condition +
                 increment +
                block +
                "\n}";
    }
    @Override
    public String generateCode() {
        String initCode = (initializer != null) ? initializer.generateCode() : "";
        String condCode = (condition != null) ? condition.generateCode() : "";
        String incCode  = (increment != null) ? increment.generateCode() : "";
        String blockCode = (block != null) ? block.generateCode() : "{}";

        return "for (" + initCode + "; " + condCode + "; " + incCode + ") " + blockCode;
    }
}
