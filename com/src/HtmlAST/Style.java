package HtmlAST;

import AST.TreeNode;

public class Style extends TreeNode {
    private String styleContent;  // Contains the content of the style block
    private boolean isShortBody;  // Flag to distinguish between full and short style bodies

    // Constructor for full style body
    public Style(String styleContent) {
        this.styleContent = styleContent;
        this.isShortBody = false;
    }

    // Constructor for short style body
    public Style(String styleContent, boolean isShortBody) {
        this.styleContent = styleContent;
        this.isShortBody = isShortBody;
    }

    // Getter and setter methods
    public String getStyleContent() {
        return styleContent;
    }

    public void setStyleContent(String styleContent) {
        this.styleContent = styleContent;
    }

    public boolean isShortBody() {
        return isShortBody;
    }

    public void setShortBody(boolean shortBody) {
        isShortBody = shortBody;
    }

    @Override
    public String toString() {
        return "Style{" +
                "styleContent='" + styleContent + '\'' +
                ", isShortBody=" + isShortBody +
                '}';
    }
    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();
        code.append("<style");

        if (Boolean.TRUE.equals(isShortBody)) {
            code.append(">").append(styleContent).append("</style>");
        } else {
            code.append(">\n");
            code.append(styleContent).append("\n");
            code.append("</style>");
        }

        return code.toString();
    }

}
