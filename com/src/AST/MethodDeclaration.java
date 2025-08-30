package AST;

import java.util.List;

public class MethodDeclaration extends TreeNode {
    private String name; // Method name (IDENTIFIER)
    private Modifier modifier; // List of modifiers
    private ParameterList parameterList; // List of parameters
    private String returnType; // Optional return type
    private Block block; // Block of statements

    public MethodDeclaration(String name, Modifier modifier, ParameterList parameterList, String returnType, Block block) {
        this.name = name;
        this.modifier = modifier;
        this.parameterList = parameterList;
        this.returnType = returnType;
        this.block = block;
    }

    public String getName() {
        return name;
    }

    public Modifier getModifiers() {
        return modifier;
    }

    public ParameterList getParameterList() {
        return parameterList;
    }

    public String getReturnType() {
        return returnType;
    }

    public Block getBlock() {
        return block;
    }

    @Override
    public String toString() {
        return "\nMethodDeclaration{" +
                "\nname='" + name + '\'' +
                ",\nmodifiers=" + modifier +
                ",\nparameterList=" + parameterList +
                ",\nreturnType='" + (returnType != null ? returnType : "void") + '\'' +
                ",\nblock=" + block +
                '}';
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // ✅ المعدّل
        if (modifier != null) {
            String modCode = modifier.generateCode();
            if (modCode != null && !modCode.isBlank()) {
                sb.append(modCode).append(" ");
            }
        }

        // ✅ اسم الدالة
        sb.append(name);

        // ✅ المعاملات
        sb.append("(");
        if (parameterList != null) {
            sb.append(parameterList.generateCode());
        }
        sb.append(")");

        // ✅ نوع الإرجاع
        sb.append(": ").append(returnType != null ? returnType : "void");

        // ✅ جسم الدالة
        sb.append(" ");
        if (block != null) {
            sb.append(block.generateCode());
        } else {
            sb.append("{}");
        }

        return sb.toString();
    }
}

