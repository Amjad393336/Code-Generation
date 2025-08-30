package AST;

public class ClassMember extends TreeNode {
    private TreeNode member; // Represents any of the possible class member types

    public ClassMember(TreeNode member) {
        this.member = member;
    }

    public TreeNode getMember() {
        return member;
    }

    @Override
    public String toString() {
        return "\nClassMember{" +
                member +
                "}";
    }
    @Override
    public String generateCode() {
        // توليد الكود من العضو الداخلي مباشرة
        return member.generateCode();
    }

}
