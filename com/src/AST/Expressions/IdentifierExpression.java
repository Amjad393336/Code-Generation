package AST.Expressions;




public class IdentifierExpression extends Expression {
    private String name;

    public IdentifierExpression(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "\nIdentifierExpression{"+name+"\n}";
    }
    @Override
    public String generateCode() {
        return name;
    }

}
