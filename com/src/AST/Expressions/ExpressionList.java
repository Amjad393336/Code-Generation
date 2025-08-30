

package AST.Expressions;

import AST.TreeNode;
import AST.ListStructure;

public class ExpressionList extends Expression {
    private TreeNode expression;
    private ListStructure list;

    public ExpressionList(TreeNode expression, ListStructure list) {
        this.expression = expression;
        this.list = list;
    }

    @Override
    public String toString() {
        return "\nExpressionList{"+expression + " " + list+"\n}";
    }
    @Override
    public String generateCode() {
        // ⚠️ تحذير: لا تستخدم هذا التعبير في تعيين متغيرات أو داخل ElementAccess
        StringBuilder code = new StringBuilder();

        if (expression != null) {
            code.append(expression.generateCode());
        }

        if (list != null && !list.getItems().isEmpty()) {
            for (TreeNode item : list.getItems()) {
                code.append(", ").append(item.generateCode());
            }
        }

        return code.toString();
    }
}
