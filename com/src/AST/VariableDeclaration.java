package AST;

import AST.Expressions.Expression;

public class VariableDeclaration extends TreeNode {
    private String modifier;
    private String type;
    private String name; // Variable name (IDENTIFIER)
    private TreeNode expression; // Optional expression (COLON expression)
    private TreeNode initialValue; // Optional initial value (EQUAL expression)
    private String alias; // Optional alias for the variable (AS IDENTIFIER)

    public VariableDeclaration(String modifier, String type, String name, TreeNode expression, TreeNode initialValue, String alias) {
        this.modifier = modifier;
        this.type = type;
        this.name = name;
        this.expression = expression;
        this.initialValue = initialValue;
        this.alias = alias;
    }

    public String getModifier() {
        return modifier;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public TreeNode getExpression() {
        return expression;
    }

    public TreeNode getInitialValue() {
        return initialValue;
    }

    public String getAlias() {
        return alias;
    }

    @Override
    public String toString() {
        return "\nVariableDeclaration{" +
                "modifier='" + modifier + '\'' +
                ", type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", expression=" + expression +
                ", initialValue=" + initialValue +
                ", alias='" + alias + '\'' +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();

        if (modifier != null && !modifier.isEmpty()) {
            code.append(modifier).append(" ");
        }

        code.append(name);

        if (type != null && !type.isEmpty()) {
            code.append(": ").append(type);
        }

        if (expression != null) {
            code.append(": ").append(expression.generateCode());
        }

        if (initialValue != null) {
            code.append(" = ").append(initialValue.generateCode());
        }

        if (alias != null && !alias.isEmpty()) {
            code.append(" as ").append(alias);
        }

        code.append(";");

        return code.toString();
    }
}
