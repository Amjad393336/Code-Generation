package HtmlAST;

import java.util.ArrayList;
import java.util.List;
import AST.TreeNode;

public class HtmlElements extends TreeNode {
    private List<TreeNode> preMisc = new ArrayList<>();
    private HtmlElement htmlElement;
    private List<TreeNode> postMisc = new ArrayList<>();

    public List<TreeNode> getPreMisc() {
        return preMisc;
    }

    public void setPreMisc(List<TreeNode> preMisc) {
        this.preMisc = preMisc;
    }

    public HtmlElement getHtmlElement() {
        return htmlElement;
    }

    public void setHtmlElement(HtmlElement htmlElement) {
        this.htmlElement = htmlElement;
    }

    public List<TreeNode> getPostMisc() {
        return postMisc;
    }

    public void setPostMisc(List<TreeNode> postMisc) {
        this.postMisc = postMisc;
    }

    public void addPreMisc(TreeNode misc) {
        this.preMisc.add(misc);
    }

    public void addPostMisc(TreeNode misc) {
        this.postMisc.add(misc);
    }

    @Override
    public String toString() {
        return "HtmlElements{" +
                "preMisc=" + preMisc +
                ", htmlElement=" + htmlElement +
                ", postMisc=" + postMisc +
                '}';
    }
    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();

        for (TreeNode node : preMisc) {
            code.append(node.generateCode()).append("\n");
        }

        if (htmlElement != null) {
            code.append(htmlElement.generateCode()).append("\n");
        }

        for (TreeNode child : children) {
            code.append(child.generateCode()).append("\n");
        }

        for (TreeNode node : postMisc) {
            code.append(node.generateCode()).append("\n");
        }

        return code.toString().trim();
    }}