package AST;

public class Property extends TreeNode {
    private String name; // Property name (IDENTIFIER)
    private TreeNode value; // The value, which could be an expression or imports


    public Property(String name, TreeNode value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public TreeNode getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "\nProperty{" +
                "name=" + name +
                ", value=" + value +
                "\n}";
    }
    @Override
    public String generateCode() {
        return name + ": " + value.generateCode() + ",";
    }
}
