package AST;

public class PropertyDeclaration extends TreeNode {
    private Modifier modifier; // Optional modifier
    private Property property; // The property
    private TreeNode value;     // Optional assigned value (expression)

    public PropertyDeclaration(Modifier modifier, Property property, TreeNode value) {
        this.modifier = modifier;
        this.property = property;
        this.value = value;
    }

    public Modifier getModifier() {
        return modifier;
    }

    public Property getProperty() {
        return property;
    }

    public TreeNode getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "\nPropertyDeclaration{" +
                 "\nmodifier=" + modifier+
                ", \nproperty=" + property +
             ",\n value=" +  value +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // modifier (مثل public أو private)
        if (modifier != null) {
            sb.append(modifier.generateCode()).append(" ");
        }

        // اسم الخاصية
        sb.append(property.generateCode());

        // القيمة الابتدائية
        if (value != null) {
            sb.append(" = ").append(value.generateCode());
        }

        sb.append(";");
        return sb.toString();
    }

}
