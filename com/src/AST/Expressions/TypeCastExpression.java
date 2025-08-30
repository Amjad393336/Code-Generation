package AST.Expressions;


import AST.TreeNode;


public class TypeCastExpression extends Expression {
    private TreeNode expression;
    private String typeIdentifier;

    public TypeCastExpression(TreeNode expression, String typeIdentifier) {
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
        return "\nTypeCastExpression{" +
               expression +
                ", typeIdentifier='" + typeIdentifier + '\'' +
                "\n}";
    }
    @Override
    public String generateCode() {
        String exprCode = (expression != null) ? expression.generateCode() : "";
        return "(" + typeIdentifier + ") " + exprCode;
    }
}
