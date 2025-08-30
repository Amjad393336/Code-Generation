package AST;

public class ObjectDeclaration extends TreeNode {
    private TreeNode propertyOrObjectName; // Either a property or an object name
    private ObjectInit objectInit; // The initialization of the object

    public ObjectDeclaration(TreeNode propertyOrObjectName, ObjectInit objectInit) {
        this.propertyOrObjectName = propertyOrObjectName;
        this.objectInit = objectInit;

    }

    public TreeNode getPropertyOrObjectName() {
        return propertyOrObjectName;
    }

    public ObjectInit getObjectInit() {
        return objectInit;
    }



    @Override
    public String toString() {
        return "\nObjectDeclaration{" +
                "propertyOrObjectName=" + propertyOrObjectName +
                ", objectInit=" + objectInit +
                "\n}";
    }

    @Override
    public String generateCode() {
        String nameCode = propertyOrObjectName != null ? propertyOrObjectName.generateCode() : "unnamed";
        String initCode = objectInit != null ? objectInit.generateCode() : "{}";
        return "const " + nameCode + " = " + initCode + ";";
    }
}
