package AST;

import java.util.ArrayList;
import java.util.List;

public class ObjectInit extends TreeNode {
    private String className; // The IDENTIFIER (class name)
    private ObjectType objectType; // The optional objectType
    private List<TreeNode> arguments; // List of arguments (expressions)

    public ObjectInit(String className, ObjectType objectType) {
        this.className = className;
        this.objectType = objectType;
        this.arguments = new ArrayList<>();
    }

    public void addArgument(TreeNode argument) {
        this.arguments.add(argument);
    }

    public String getClassName() {
        return className;
    }

    public ObjectType getObjectType() {
        return objectType;
    }

    public List<TreeNode> getArguments() {
        return arguments;
    }

    @Override
    public String toString() {
        return "\nObjectInit{" +
                "className='" + className + '\'' +
                ", objectType=" + (objectType != null ? objectType.toString() : "null") +
                ", arguments=" + arguments +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // نوع التهيئة (مثل new أو فارغ)
        if (objectType != null) {
            sb.append(objectType.generateCode()).append(" ");
        }

        sb.append(className).append("(");

        for (int i = 0; i < arguments.size(); i++) {
            sb.append(arguments.get(i).generateCode());
            if (i < arguments.size() - 1) {
                sb.append(", ");
            }
        }

        sb.append(")");
        return sb.toString();
    }
}
