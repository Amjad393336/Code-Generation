package AST;

public class Literal extends TreeNode {
    private Object value;
    private String type;

    public Literal(Object value, String type) {
        this.value = value;
        this.type = type;
    }

    public Object getValue() {
        return value;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "\nLiteral{" +
                "value=" + value +
                ", type='" + type + '\'' +
                '}';
    }
    @Override
    public String generateCode() {
        if (value == null) return "null";

        switch (type.toLowerCase()) {
            case "string":
                return "\"" + value.toString() + "\"";
            case "char":
                return "'" + value.toString() + "'";
            case "boolean":
            case "number":
            case "int":
            case "float":
            case "double":
                return value.toString();
            default:
                return value.toString(); // fallback
        }
    }
}
