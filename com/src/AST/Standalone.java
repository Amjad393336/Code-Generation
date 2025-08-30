package AST;

public class Standalone extends TreeNode {
    private boolean value;

    public Standalone(boolean value) {
        this.value = value;
    }

    public boolean getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "\nStandalone{" +
                value +
                "\n}";
    }
    @Override
    public String generateCode() {
        // توليد الكود المناسب للقيمة المنطقية
        // مثال: "true;" أو "false;"
        return value ? "true;" : "false;";
    }
}
