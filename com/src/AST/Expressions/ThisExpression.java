package AST.Expressions;




public class ThisExpression extends Expression {
    @Override
    public String toString() {
        return "ThisExpression";
    }

    @Override
    public String generateCode() {
        return "this";
    }

}
