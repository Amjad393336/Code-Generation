package AST;

public class Modifier extends TreeNode{

    private String type;

    public Modifier(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "\nModifier{" +
                type +
                '}';
    }
    @Override
    public String generateCode() {
        // استبدال "const" بـ "public" داخل الكلاس
        if ("const".equalsIgnoreCase(type)) {
            return "public";
        }
        return type.toLowerCase();
    }
}
