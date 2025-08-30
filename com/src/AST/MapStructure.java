package AST;

import java.util.LinkedHashMap;
import java.util.Map;

public class MapStructure extends TreeNode {
    private Map<ItemsStructures, ItemsStructures> entries;

    public MapStructure() {
        this.entries = new LinkedHashMap<>();
    }

    public void addEntry(ItemsStructures key, ItemsStructures value) {
        this.entries.put(key, value);
    }

    public Map<ItemsStructures, ItemsStructures> getEntries() {
        return entries;
    }

    @Override
    public String toString() {
        return "\nMapStructure{" +
               entries +
                '}';
    }
    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();
        code.append("{\n");
        for (Map.Entry<ItemsStructures, ItemsStructures> entry : entries.entrySet()) {
            code.append("  ")
                    .append(entry.getKey().generateCode())
                    .append(": ")
                    .append(entry.getValue().generateCode())
                    .append(",\n");
        }
        code.append("}");
        return code.toString();
    }
}
