package AST;

public class ObjectName extends TreeNode {
    private String name; // The IDENTIFIER
    private ObjectType type; // The optional objectType

    public ObjectName(String name, ObjectType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public ObjectType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "\nObjectName{" +
                "name='" + name + '\'' +
                ", type=" + (type != null ? type.toString() : "null") +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        if (type != null) {
            sb.append(type.generateCode()).append(" ");
        }

        sb.append(name);
        return sb.toString();
    }
}
