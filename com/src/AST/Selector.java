package AST;

public class Selector extends TreeNode {
    private String selector;

    public Selector(String selector) {
        this.selector = selector;
    }

    public String getSelector() {
        return selector;
    }

    @Override
    public String toString() {
        return "\nSelector{" +
                selector +
                "\n}";
    }
    @Override
    public String generateCode() {
        // توليد الكود المناسب للـ selector، مثلاً CSS أو HTML ID
        return selector != null ? selector : "";
    }
}
