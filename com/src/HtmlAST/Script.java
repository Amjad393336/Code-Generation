package HtmlAST;

import AST.TreeNode;

public class Script extends TreeNode {
    private String scriptContent;  // Contains the content of the script block
    private boolean isShortBody;  // Flag to distinguish between full and short script bodies

    // Constructor for full script body
    public Script(String scriptContent) {
        this.scriptContent = scriptContent;
        this.isShortBody = false;
    }

    // Constructor for short script body
    public Script(String scriptContent, boolean isShortBody) {
        this.scriptContent = scriptContent;
        this.isShortBody = isShortBody;
    }

    // Getter and setter methods
    public String getScriptContent() {
        return scriptContent;
    }

    public void setScriptContent(String scriptContent) {
        this.scriptContent = scriptContent;
    }

    public boolean isShortBody() {
        return isShortBody;
    }

    public void setShortBody(boolean shortBody) {
        isShortBody = shortBody;
    }

    @Override
    public String toString() {
        return "Script{" +
                "scriptContent='" + scriptContent + '\'' +
                ", isShortBody=" + isShortBody +
                '}';
    }
    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();
        code.append("<script");

        if (Boolean.TRUE.equals(isShortBody)) {
            code.append(">").append(scriptContent).append("</script>");
        } else {
            code.append(">\n");
            code.append(scriptContent).append("\n");
            code.append("</script>");
        }

        return code.toString();
    }
}
