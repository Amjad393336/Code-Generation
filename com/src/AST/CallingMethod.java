package AST;

import java.util.ArrayList;
import java.util.List;

public class CallingMethod extends TreeNode {
    private String methodName; // Method name (IDENTIFIER or CATCH)
    private List<TreeNode> arguments; // List of arguments (expressions)
    private List<Object> chainedCalls; // Chained calls (CallingMethod, dataStructure, or plain string for IDENTIFIER)

    public CallingMethod(String methodName) {
        this.methodName = methodName;
        this.arguments = new ArrayList<>();
        this.chainedCalls = new ArrayList<>();
    }

    public void addArgument(TreeNode argument) {
        arguments.add(argument);
    }

    public void addChainedCall(Object chainedCall) {
        chainedCalls.add(chainedCall);
    }

    public String getMethodName() {
        return methodName;
    }

    public List<TreeNode> getArguments() {
        return arguments;
    }

    public List<Object> getChainedCalls() {
        return chainedCalls;
    }

    @Override
    public String toString() {
        return "CallingMethod{" +
                "methodName='" + methodName + '\'' +
               arguments +
                ", chainedCalls=" + chainedCalls +
                '}';
    }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // توليد الاستدعاء الأساسي
        sb.append(methodName).append("(");
        for (int i = 0; i < arguments.size(); i++) {
            sb.append(arguments.get(i).generateCode());
            if (i < arguments.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");

        // توليد الاستدعاءات المتسلسلة
        for (Object call : chainedCalls) {
            if (call instanceof TreeNode) {
                sb.append(".").append(((TreeNode) call).generateCode());
            } else if (call instanceof String) {
                sb.append(".").append(call);
            } else {
                sb.append(".").append(call.toString());
            }
        }

        return sb.toString();
    }
}
