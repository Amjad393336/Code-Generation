package AST;

import AST.Expressions.Expression;

import java.util.ArrayList;
import java.util.List;

public class ShortIf extends TreeNode {
    private TreeNode expression;            // The condition for the if statement
    private Statement statement;              // The statement executed if the condition is true
    private List<ShortElseIf> shortElseIfs;   // A list of else-if blocks
    private ShortElse shortElse;              // The else block at the end

    public ShortIf(TreeNode expression, Statement statement) {
        this.expression = expression;
        this.statement = statement;
        this.shortElseIfs = new ArrayList<>();
    }

    public void addShortElseIf(ShortElseIf shortElseIf) {
        this.shortElseIfs.add(shortElseIf);
    }

    public void setShortElse(ShortElse shortElse) {
        this.shortElse = shortElse;
    }

    public TreeNode getExpression() {
        return expression;
    }

    public Statement getStatement() {
        return statement;
    }

    public List<ShortElseIf> getShortElseIfs() {
        return shortElseIfs;
    }

    public ShortElse getShortElse() {
        return shortElse;
    }

    @Override
    public String toString() {
        return "\nShortIf{" +
                expression +
                statement +
                shortElseIfs +
               shortElse +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();

        code.append("if (").append(expression.generateCode()).append(") ");
        code.append(statement.generateCode());

        for (ShortElseIf elseIf : shortElseIfs) {
            code.append(" else if (").append(elseIf.getExpression().generateCode()).append(") ");
            code.append(elseIf.getStatement().generateCode());
        }

        if (shortElse != null) {
            code.append(" else ");
            code.append(shortElse.getStatement().generateCode());
        }

        return code.toString();
    }
}
