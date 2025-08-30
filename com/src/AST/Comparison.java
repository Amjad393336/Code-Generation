package AST;

public class Comparison extends TreeNode {
    private String comparison;

    public Comparison(String comparison) {
        this.comparison = comparison;
    }

    public String getComparison() {
        return comparison;
    }

    @Override
    public String toString() {
        return "\nComparison{" +
                comparison +
                "\n}";
    }
    @Override
    public String generateCode() {
        return comparison;
    }
}
