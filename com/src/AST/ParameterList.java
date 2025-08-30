package AST;

import java.util.ArrayList;
import java.util.List;

public class ParameterList extends TreeNode {
    private List<Parameter> parameters; // List of parameters

    public ParameterList() {
        this.parameters = new ArrayList<>();
    }

    public void addParameter(Parameter parameter) {
        this.parameters.add(parameter);
    }

    public List<Parameter> getParameters() {
        return parameters;
    }

    @Override
    public String toString() {
        return "\nParameterList{" +
                "\nparameters=" + parameters +
                "\n}";
    }
    @Override
    public String generateCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < parameters.size(); i++) {
            code.append(parameters.get(i).generateCode());
            if (i < parameters.size() - 1) {
                code.append(", ");
            }
        }
        return code.toString();
    }
}
