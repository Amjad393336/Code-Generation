package HtmlAST;

import AST.TreeNode;

public class ScriptletOrSeaWs extends TreeNode {
    private String content;

    public ScriptletOrSeaWs(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "ScriptletOrSeaWs{" +
                "content='" + content + '\'' +
                '}';
    }
    @Override
    public String generateCode() {
        return content;
    }

}
