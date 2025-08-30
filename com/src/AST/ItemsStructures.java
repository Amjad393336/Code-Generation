package AST;

public class ItemsStructures extends TreeNode{

        private Object structure;

        public ItemsStructures(Object structure) {
            this.structure = structure;
        }

        public Object getStructure() {
            return structure;
        }

        @Override
        public String toString() {
            return "\nItemsStructure{" +
                     structure +
                    '}';
        }
    @Override
    public String generateCode() {
        if (structure instanceof TreeNode) {
            return ((TreeNode) structure).generateCode();
        } else if (structure != null) {
            return structure.toString();
        } else {
            return "";
        }
    }


}
