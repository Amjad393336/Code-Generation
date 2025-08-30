package AST;

import java.util.ArrayList;
import java.util.List;

public class Block extends TreeNode {
    private List<Statement> statements; // List of statements
    private ReturnStatement returnStatement;

    public Block() {
        this.statements =new ArrayList<>();
    }
  public   void addStatment(Statement statement){
        this.statements.add(statement);

    }

    public ReturnStatement getReturnStatement() {
        return returnStatement;
    }

    public void setReturnStatement(ReturnStatement returnStatement) {
        this.returnStatement = returnStatement;
    }

    @Override
    public String toString() {
        return "\nBlock{" +
               statements +
               ( returnStatement!=null? returnStatement.toString() :"" )+
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");

        for (Statement stmt : statements) {
            sb.append("  ").append(stmt.generateCode()).append("\n");
        }

        if (returnStatement != null) {
            sb.append("  ").append(returnStatement.generateCode()).append("\n");
        }

        sb.append("}");
        return sb.toString();
    }
}
