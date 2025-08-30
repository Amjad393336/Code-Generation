package HtmlAST;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import AST.TreeNode;

public class HtmlElement extends TreeNode {
    private String tagName;
    private List<TreeNode> attributes = new ArrayList<>();
    private TreeNode content;
    private boolean selfClosing = false;
    private String closingTagName;

    // For Script and Style
    private Script scriptContent;
    private Style styleContent;
    public HtmlElement() {

    }
    public HtmlElement(String tagName, TreeNode content) {
        this.tagName = tagName;
        this.content = content;
    }

    public HtmlElement(String body) {
        super();
    }

    public HtmlElement(String tagName, String textContent) {
        this.tagName = tagName;
        this.content = new HtmlChardata(textContent); // يفترض أن TextNode يرث من TreeNode
    }


    // Getters and Setters
    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public List<TreeNode> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<TreeNode> attributes) {
        this.attributes = attributes;
    }

    public TreeNode getContent() {
        return content;
    }

    public void setContent(TreeNode content) {
        this.content = content;
    }

    public boolean isSelfClosing() {
        return selfClosing;
    }

    public void setSelfClosing(boolean selfClosing) {
        this.selfClosing = selfClosing;
    }

    public String getClosingTagName() {
        return closingTagName;
    }

    public void setClosingTagName(String closingTagName) {
        this.closingTagName = closingTagName;
    }

    public Script getScriptContent() {
        return scriptContent;
    }

    public void setScriptContent(Script scriptContent) {
        this.scriptContent = scriptContent;
    }

    public Style getStyleContent() {
        return styleContent;
    }

    public void setStyleContent(Style styleContent) {
        this.styleContent = styleContent;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("HtmlElement{")
                .append("tagName='").append(tagName).append('\'')
                .append(", attributes=").append(attributes)
                .append(", content=").append(content)
                .append(", selfClosing=").append(selfClosing)
                .append(", closingTagName='").append(closingTagName).append('\'')
                .append(", scriptContent='").append(scriptContent).append('\'')
                .append(", styleContent='").append(styleContent).append('\'')
                .append('}');
        return builder.toString();
    }
    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();

        code.append("<").append(tagName);

        for (TreeNode attr : attributes) {
            code.append(" ").append(attr.generateCode());
        }

        if (selfClosing) {
            code.append(" />");
            return code.toString();
        }

        code.append(">");

        if (scriptContent != null) {
            code.append(scriptContent.generateCode());
        } else if (styleContent != null) {
            code.append(styleContent.generateCode());
        } else if (content != null) {
            code.append(content.generateCode());
        }

        code.append("</").append(closingTagName != null ? closingTagName : tagName).append(">");
        return code.toString();
    }}