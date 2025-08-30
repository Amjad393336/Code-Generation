//package AST;
//
//public interface TreeNode {
//}
package AST;

import HtmlAST.HtmlElement;

import java.util.ArrayList;
import java.util.List;

public abstract class TreeNode {
    protected List<TreeNode> children = new ArrayList<>();

    /** يضيف عقدة فرعية إلى كل العقد التي تستخدمها */
    public void addChild(TreeNode child) {
        children.add(child);
    }

    /** تجريد لإجبار كل عقدة على تحويل نفسها إلى نص */
    @Override
    public abstract String toString();
    public abstract String generateCode();

    public TreeNode[] getChildren() {
        return children.toArray(new TreeNode[0]);
    }


    // لاحقاً لو أردت Visitor:
    // public abstract <T> T accept(ASTVisitor<T> visitor);
}
