package AST.Expressions;


import AST.TreeNode;


public class GenericTypeExpression extends Expression {
    private TreeNode expression;
    private String typeIdentifier;

    public GenericTypeExpression(TreeNode expression, String typeIdentifier) {
        this.expression = expression;
        this.typeIdentifier = typeIdentifier;
    }

    public TreeNode getExpression() {
        return expression;
    }

    public String getTypeIdentifier() {
        return typeIdentifier;
    }

    @Override
    public String toString() {
        return "\nGenericTypeExpression{" +
                expression +
                ", typeIdentifier='" + typeIdentifier + '\'' +
                "\n}";
    }
    @Override
    public String generateCode() {
        String exprCode = (expression != null) ? expression.generateCode() : "";
        String typeCode = (typeIdentifier != null && !typeIdentifier.isEmpty()) ? typeIdentifier : "any";

        return exprCode + "<" + typeCode + ">";
    }
}
