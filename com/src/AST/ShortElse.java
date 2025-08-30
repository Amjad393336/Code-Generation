package AST;

public class ShortElse extends TreeNode {
    private Statement statement;

    public ShortElse(Statement statement) {
        this.statement = statement;
    }

    public Statement getStatement() {
        return statement;
    }

    @Override
    public String toString() {
        return "\nShortElse{" +
                "statement=" + statement +
                "\n}";
    }

    @Override
    public String generateCode() {
        if (statement == null) {
            return ""; // لا توليد إذا لم يكن هناك محتوى
        }

        return "else " + statement.generateCode();
    }
}
