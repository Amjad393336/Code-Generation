package AST;

import java.util.ArrayList;
import java.util.List;

public class NgOn extends TreeNode {
    private String type; // Either NGONINIT or NGONCHANGES
    private ParameterList parameters; // List of parameters
    private String returnType; // Optional return type
    private Block block; // Block content

    public NgOn(String type,ParameterList parameters, String returnType, Block block) {
        this.type = type;
        this.parameters = parameters;
        this.returnType = returnType;
        this.block = block;
    }

    public String getType() {
        return type;
    }


    public String getReturnType() {
        return returnType;
    }

    public Block getBlock() {
        return block;
    }

    @Override
    public String toString() {
        return "\nNgOn{" +
                "type='" + type + '\'' +
                  parameters +
                ", returnType='" + (returnType != null ? returnType : "void") + '\'' +
                   block +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // تعليق توضيحي
        sb.append("// Angular lifecycle hook: ").append(type).append("\n");

        // توقيع الدالة
        sb.append(type).append("(");
        if (parameters != null) {
            sb.append(parameters.generateCode());
        }
        sb.append(")");

        // نوع الإرجاع (اختياري)
        if (returnType != null && !returnType.equals("void")) {
            sb.append(": ").append(returnType);
        }

        // جسم الدالة
        sb.append(" ");
        if (block != null) {
            sb.append(block.generateCode());
        } else {
            sb.append("{}");
        }

        return sb.toString();
    }
}
