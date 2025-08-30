package AST;

public class Template extends TreeNode {
    private String template;

    public Template(String template) {
        this.template = template;
    }

    public String getTemplate() {
        return template;
    }

    @Override
    public String toString() {
        return "\nTemplate{" +
                 template+
                "\n}";
    }
    @Override
    public String generateCode() {
        return "template: " + template + "";
    }
}
