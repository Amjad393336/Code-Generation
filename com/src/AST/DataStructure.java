package AST;

public class DataStructure extends TreeNode {
    private TreeNode structure; // Can be ListStructure or MapStructure

    public DataStructure(TreeNode structure) {
        this.structure = structure;
    }

    public TreeNode getStructure() {
        return structure;
    }

    @Override
    public String toString() {
        return "\nDataStructure{" +
                structure +
                "\n}";
    }

    @Override
    public String generateCode() {
        if (structure != null) {
            return structure.generateCode();
        } else {
            return "// No structure defined";
        }
    }
}
