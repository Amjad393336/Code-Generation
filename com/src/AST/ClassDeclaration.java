package AST;

import java.util.ArrayList;
import java.util.List;

public class ClassDeclaration extends TreeNode {
    private TreeNode modifier; // Optional modifier (e.g., public, private, etc.)
    private String name; // Class name
    private String parentOrInterface; // Optional parent or interface
    private List<ClassMember> members; // List of class members

    public ClassDeclaration(TreeNode modifier, String name, String parentOrInterface) {
        this.modifier = modifier;
        this.name = name;
        this.parentOrInterface = parentOrInterface;
        this.members = new ArrayList<>();
    }

    public void addMember(ClassMember member) {
        members.add(member);
    }

    @Override
    public String toString() {
        return "ClassDeclaration{" +
               modifier + '\'' +
                ", name='" + name + '\'' +
                ", parentOrInterface='" + parentOrInterface + '\'' +
                   "\nmembers:" +    members +
                "\n}";
    }

    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // Modifier
        if (modifier != null) {
            sb.append(modifier.generateCode()).append(" ");
        }

        // Class name and inheritance
        sb.append("class ").append(name);
        if (parentOrInterface != null && !parentOrInterface.isEmpty()) {
            sb.append(" extends ").append(parentOrInterface);
        }
        sb.append(" {\n");

        // Members
        for (ClassMember member : members) {
            sb.append(indent(member.generateCode(), 1)).append("\n");
        }

        sb.append("}\n");
        return sb.toString();
    }

    private String indent(String code, int level) {
        StringBuilder indented = new StringBuilder();
        String[] lines = code.split("\n");
        String prefix = "    ".repeat(level);
        for (String line : lines) {
            indented.append(prefix).append(line).append("\n");
        }
        return indented.toString();
    }
}
