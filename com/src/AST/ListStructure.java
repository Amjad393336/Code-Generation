package AST;

import java.util.ArrayList;
import java.util.List;

public class ListStructure extends TreeNode {
    private List<ItemsStructures> items;

    public ListStructure() {
        this.items = new ArrayList<>();
    }

    public void addItem(ItemsStructures item) {
        this.items.add(item);
    }

    public List<ItemsStructures> getItems() {
        return items;
    }

    @Override
    public String toString() {
        return "\nListStructure{" +
                 items +
                '}';
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < items.size(); i++) {
            sb.append("  ").append(items.get(i).generateCode());
            if (i < items.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}
