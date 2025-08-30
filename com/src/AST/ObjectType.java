package AST;

import java.util.ArrayList;
import java.util.List;

public class ObjectType extends TreeNode {
    private List<TypeWithList> types; // List of types with optional lists

    public ObjectType() {
        this.types = new ArrayList<>();
    }

    public void addType(String identifier, TreeNode list) {
        this.types.add(new TypeWithList(identifier, list));
    }

    public List<TypeWithList> getTypes() {
        return types;
    }

    @Override
    public String toString() {
        return "\nObjectType{" +
                "types=" + types +
                "\n}";
    }

    // Helper class to represent type with optional list
    public static class TypeWithList {
        private String identifier;
        private TreeNode list;

        public TypeWithList(String identifier,TreeNode list) {
            this.identifier = identifier;
            this.list = list;
        }

        public String getIdentifier() {
            return identifier;
        }

        public TreeNode getList() {
            return list;
        }

        @Override
        public String toString() {
            return "\nTypeWithList{" +
                    "identifier='" + identifier + '\'' +
                   list!=null? ", list=" + list :""+
                    "\n}";
        }

    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < types.size(); i++) {
            TypeWithList type = types.get(i);
            sb.append(type.getIdentifier());

            if (type.getList() != null) {
                sb.append(type.getList().generateCode());
            }

            if (i < types.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
