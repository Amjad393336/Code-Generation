package AST;

import AST.Expressions.Expression;

import java.util.ArrayList;
import java.util.List;

public class IfStatement extends TreeNode {
    private TreeNode condition; // The condition for the if statement
    private Block block; // The block to execute if the condition is true
    private List<ElseIfStatement> elseIfStatements; // List of elseif statements
    private ElseStatement elseStatement; // The else block, if any

    public IfStatement(TreeNode condition, Block block) {
        this.condition = condition;
        this.block = block;
        this.elseIfStatements = new ArrayList<>();
    }

    public void addElseIfStatement(ElseIfStatement elseIfStatement) {
        this.elseIfStatements.add(elseIfStatement);
    }

    public void setElseStatement(ElseStatement elseStatement) {
        this.elseStatement = elseStatement;
    }

    public TreeNode getCondition() {
        return condition;
    }

    public Block getBlock() {
        return block;
    }

    public List<ElseIfStatement> getElseIfStatements() {
        return elseIfStatements;
    }

    public ElseStatement getElseStatement() {
        return elseStatement;
    }

    @Override
    public String toString() {
        return "\nIfStatement{" +
               condition +
             block +
               elseIfStatements +
                elseStatement +
               "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // if
        sb.append("if (").append(condition.generateCode()).append(") ");
        sb.append(block.generateCode());

        // else if
        for (ElseIfStatement elseIf : elseIfStatements) {
            sb.append("\n").append(elseIf.generateCode());
        }

        // else
        if (elseStatement != null) {
            sb.append("\n").append(elseStatement.generateCode());
        }

        return sb.toString();
    }
}
