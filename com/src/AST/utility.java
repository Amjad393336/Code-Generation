package AST;

import java.util.ArrayList;
import java.util.List;

public class utility {
    public static List<TreeNode> collectAllNodes(TreeNode root) {
        List<TreeNode> result = new ArrayList<>();
        traverse(root, result);
        return result;
    }

    private static void traverse(TreeNode node, List<TreeNode> result) {
        result.add(node);
        for (TreeNode child : node.getChildren()) {
            traverse(child, result);
        }
    }
}
