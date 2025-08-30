package AST;

import java.util.ArrayList;
import java.util.List;

public class ObjectLiteral extends TreeNode {
    private List<Property> properties; // List of properties in the object literal

    public ObjectLiteral() {
        this.properties = new ArrayList<>();
    }

    public void addProperty(Property property) {
        this.properties.add(property);
    }

    public List<Property> getProperties() {
        return properties;
    }

    @Override
    public String toString() {
        return "\nObjectLiteral{" +
                "properties=" + properties +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        for (int i = 0; i < properties.size(); i++) {
            sb.append("  ").append(properties.get(i).generateCode());
            if (i < properties.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
}
