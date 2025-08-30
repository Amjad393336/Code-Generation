package AST;

import java.util.ArrayList;
import java.util.List;

public class ArrowMethod extends TreeNode {
    private Modifier modifier;         // Optional modifier (e.g., PUBLIC, PRIVATE)
    private String name;             // Optional method name (IDENTIFIER)
    private ParameterList parameters; // List of parameters
    private String returnType;       // Optional return type (IDENTIFIER)
    private List<Statement> statements; // List of statements inside the method block

    public ArrowMethod(Modifier modifier, String name, ParameterList parameters, String returnType) {
        this.modifier = modifier;
        this.name = name;
        this.parameters = parameters;
        this.returnType = returnType;
        this.statements = new ArrayList<>();
    }

    public void addStatement(Statement statement) {
        this.statements.add(statement);
    }

    public Modifier getModifier() {
        return modifier;
    }

    public String getName() {
        return name;
    }

    public ParameterList getParameters() {
        return parameters;
    }

    public String getReturnType() {
        return returnType;
    }

    public List<Statement> getStatements() {
        return statements;
    }

    @Override
    public String toString() {
        return "\nArrowMethod{" +
                modifier + '\'' +
                ", name='" + name + '\'' +
                 parameters +
                ", returnType='" + returnType + '\'' +
                statements +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // المعدّل
        if (modifier != null) {
            sb.append(modifier.generateCode()).append(" ");
        }

        // نوع الإرجاع
        sb.append(returnType != null ? returnType : "void").append(" ");

        // اسم الدالة
        sb.append(name).append("(");

        // المعاملات
        if (parameters != null) {
            sb.append(parameters.generateCode());
        }

        sb.append(") {\n");

        // التعليمات داخل جسم الدالة
        for (Statement stmt : statements) {
            sb.append("  ").append(stmt.generateCode()).append("\n");
        }

        sb.append("}");

        return sb.toString();
    }

}
