package HtmlAST;

import AST.TreeNode;

public class CDATA extends TreeNode {
    private String data;

    public CDATA(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "CDATA{" + "data='" + data + "'}";
    }
    @Override
    public String generateCode() {
        return "<![CDATA[" + data + "]]>";
    }
}
