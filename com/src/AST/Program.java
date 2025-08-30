package AST;

import antlr.AngularParser;

import java.util.ArrayList;
import java.util.List;

public class Program extends TreeNode {
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Program{\n");
        for (TreeNode c : children) sb.append("\t").append(c).append("\n");
        sb.append("}");
        return sb.toString();
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        for (TreeNode child : children) {
            // تجاهل العناصر التي لا يجب طباعتها مباشرة
            if (child instanceof ImportSpecifier ||
                    (child != null && child.getClass().getSimpleName().equals("Specifier"))) {
                continue;
            }

            String code = child.generateCode().trim();
            if (!code.isEmpty()) {
                sb.append(code).append("\n");
            }
        }

        return sb.toString().trim(); // إزالة الفراغ الزائد في النهاية
    }
}
