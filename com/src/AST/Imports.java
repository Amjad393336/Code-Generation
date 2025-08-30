package AST;

import java.util.ArrayList;
import java.util.List;

public class Imports extends TreeNode {
    private List<String> imports;

    public Imports() {
        this.imports = new ArrayList<>();
    }
    public void addChild(String child){
        this.imports.add(child);

    }

    public List<String> getImports() {
        return imports;
    }

    @Override
    public String toString() {
        return "\nImports{" +
                imports +
               " '}'";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();
        for (String imp : imports) {
            sb.append("import ").append(imp).append(";\n");
        }
        return sb.toString();
    }
}
