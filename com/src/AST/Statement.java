package AST;

public class Statement extends TreeNode{
    private TreeNode statement;

    public Statement(TreeNode statement) {
        this.statement = statement;
    }

    public TreeNode getStatement() {
        return statement;
    }

    @Override
    public String toString() {

        return statement != null ? statement.toString() : "<empty statement>";
    }
    @Override
    public String generateCode() {
        // توليد الكود من العقدة الداخلية
        return statement != null ? statement.generateCode() : "";
    }
}

