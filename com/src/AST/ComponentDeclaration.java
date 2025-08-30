package AST;

import java.util.List;

public class ComponentDeclaration extends TreeNode {
    private Selector selector;
    private Standalone standalone;
    private Imports imports;
    private Url templateUrl;
    private Url styleUrl;
    private Template template;

    // Getters and setters
    public Selector getSelector() {
        return selector;
    }

    public void setSelector(Selector selector) {
        this.selector = selector;
    }

    public Standalone getStandalone() {
        return standalone;
    }

    public void setStandalone(Standalone standalone) {
        this.standalone = standalone;
    }

    public Imports getImports() {
        return imports;
    }

    public void setImports(Imports imports) {
        this.imports = imports;
    }

    public Url getTemplateUrl() {
        return templateUrl;
    }

    public void setTemplateUrl(Url templateUrl) {
        this.templateUrl = templateUrl;
    }

    public Url getStyleUrl() {
        return styleUrl;
    }

    public void setStyleUrl(Url styleUrl) {
        this.styleUrl = styleUrl;
    }

    public Template getTemplate() {
        return template;
    }

    public void setTemplate(Template template) {
        this.template = template;
    }

    @Override
    public String toString() {
        return "\nComponentDeclaration{" +
                 ((selector!=null)?"\n" +selector:"") +
                ((standalone!=null)?",\n" +standalone:"") +
                ((imports!=null)? ",\n" +imports:"") +
               ((templateUrl!=null)? ",\n" + templateUrl:"") +
                ((styleUrl!=null)? ",\n" +styleUrl:"") +
                 ((template!=null)?",\n" +template:"") +
                "\n}";
    }

    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();

        // توليد الاستيرادات
        if (imports != null) {
            sb.append(imports.generateCode()).append("\n");
        }

        // بداية تعريف الكومبوننت
        sb.append("@Component({\n");

        // selector
        if (selector != null) {
            sb.append("  selector: \"").append(selector.getSelector()).append("\",\n");
        }

        // standalone
        if (standalone != null) {
            sb.append("  standalone: ").append(standalone.getValue()).append(",\n");
        }

        // template
        if (template != null) {
            sb.append("  ").append(template.generateCode()).append(",\n");
        }

        // templateUrl
        if (templateUrl != null) {
            sb.append("  templateUrl: ").append(templateUrl.generateCode()).append(",\n");
        }

        // styleUrls
        if (styleUrl != null) {
            sb.append("  styleUrls: [").append(styleUrl.generateCode()).append("],\n");
        }

        // imports داخل @Component
        if (imports != null && !imports.getImports().isEmpty()) {
            sb.append("  imports: [");
            for (int i = 0; i < imports.getImports().size(); i++) {
                sb.append(imports.getImports().get(i));
                if (i < imports.getImports().size() - 1) sb.append(", ");
            }
            sb.append("]\n");
        }

        sb.append("})\n");

        return sb.toString();
    }
}
