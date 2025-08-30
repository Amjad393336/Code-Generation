package AST;

import AST.Expressions.Expression;

public class ShortElseIf extends TreeNode {
    private Expression expression; // The condition expression
    private Statement statement;   // The statement that follows the condition

    public ShortElseIf(Expression expression, Statement statement) {
        this.expression = expression;
        this.statement = statement;
    }

    public Expression getExpression() {
        return expression;
    }

    public Statement getStatement() {
        return statement;
    }

    @Override
    public String toString() {
        return "\nShortElseIf{" +
                "expression=" + expression +
                ", statement=" + statement +
                "\n}";
    }
    @Override
    public String generateCode() {
        // توليد كود else if مختصر
        // مثال: else if (condition) statement;
        String exprCode = (expression != null) ? expression.generateCode() : "";
        String stmtCode = (statement != null) ? statement.generateCode() : "";
        return "else if (" + exprCode + ") " + stmtCode;
    }
}
