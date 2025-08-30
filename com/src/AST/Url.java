package AST;

public class Url extends TreeNode {
    private String url;

    public Url(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String toString() {
        return "\nUrl{" +
                  url +
                "\n}";
    }
    @Override
    public String generateCode() {
        return "\"" + url + "\"";
    }

}
