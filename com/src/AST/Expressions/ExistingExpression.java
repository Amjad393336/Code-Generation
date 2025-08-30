//package AST.Expressions;
//
//import AST.TreeNode;
//
//public  class ExistingExpression extends Expression{
//    public TreeNode expression;
//
//    public ExistingExpression(TreeNode expression) {
//        this.expression = expression;
//    }
//}
package AST.Expressions;

import AST.TreeNode;

public class ExistingExpression extends Expression {
    public final TreeNode expression;

    public ExistingExpression(TreeNode expression) {
        this.expression = expression;
    }

    @Override
    public String toString() {
        // هنا يمكنك تخصيص كيفية العرض،
        // مثلاً ببساطة نرجع نص العقدة الداخلية:
        return "ExistingExpression{ " + expression.toString() + " }";
    }

    /** getter إذا احتجت للوصول الداخلي */
    public TreeNode getInnerExpression() {
        return expression;
    }
    @Override
    public String generateCode() {
        return (expression != null) ? expression.generateCode() : "";
    }

}
