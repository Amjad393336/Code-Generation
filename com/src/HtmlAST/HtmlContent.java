package HtmlAST;

import java.util.ArrayList;
import java.util.List;
import AST.TreeNode;

public class HtmlContent extends TreeNode {
    private List<HtmlChardata> chardatas = new ArrayList<>(); // List of text/whitespace
    private List<HtmlElement> htmlElements = new ArrayList<>(); // Nested elements
    private List<CDATA> cdataSections = new ArrayList<>(); // CDATA sections
    private List<HtmlComment> htmlComments = new ArrayList<>(); // HTML comments
    public HtmlContent() {}
    public HtmlContent(List<TreeNode> nodes) {
        if (nodes != null) {
            for (TreeNode node : nodes) {
                if (node instanceof HtmlChardata) {
                    chardatas.add((HtmlChardata) node);
                } else if (node instanceof HtmlElement) {
                    htmlElements.add((HtmlElement) node);
                } else if (node instanceof CDATA) {
                    cdataSections.add((CDATA) node);
                } else if (node instanceof HtmlComment) {
                    htmlComments.add((HtmlComment) node);
                }
            }
        }
    }

    // Methods to add content types
    public void addChardata(HtmlChardata chardata) {
        chardatas.add(chardata);
    }

    public void addHtmlElement(HtmlElement htmlElement) {
        htmlElements.add(htmlElement);
    }

    public void addCdata(CDATA cdata) {
        cdataSections.add(cdata);
    }

    public void addHtmlComment(HtmlComment htmlComment) {
        htmlComments.add(htmlComment);
    }

    // Getters for the content
    public List<HtmlChardata> getChardatas() {
        return chardatas;
    }

    public List<HtmlElement> getHtmlElements() {
        return htmlElements;
    }

    public List<CDATA> getCdataSections() {
        return cdataSections;
    }

    public List<HtmlComment> getHtmlComments() {
        return htmlComments;
    }

    @Override
    public String toString() {
        return "HtmlContent{" +
                "chardatas=" + chardatas +
                ", htmlElements=" + htmlElements +
                ", cdataSections=" + cdataSections +
                ", htmlComments=" + htmlComments +
                '}';
    }

    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();

        for (HtmlChardata chardata : chardatas) {
            code.append(chardata.generateCode());
        }

        for (HtmlElement element : htmlElements) {
            code.append(element.generateCode());
        }

        for (CDATA cdata : cdataSections) {
            code.append(cdata.generateCode());
        }

        for (HtmlComment comment : htmlComments) {
            code.append(comment.generateCode());
        }

        return code.toString();
    }
}
