package AST;

public class Operator extends TreeNode {
    private String operator;

    public Operator(String operator) {
        this.operator = operator;
    }

    public String getOperator() {
        return operator;
    }

    @Override
    public String toString() {
        return "\nOperator{" +
             operator  +
                "\n}";
    }

    @Override
    public String generateCode() {
        return operator != null ? operator : "";
    }
}
