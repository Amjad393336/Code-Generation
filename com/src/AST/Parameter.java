package AST;

public class Parameter extends TreeNode {
    private String name;

    public Parameter(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
    @Override
    public String generateCode() {
        return name;
    }
}
