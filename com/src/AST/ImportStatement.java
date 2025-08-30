package AST;

import java.util.ArrayList;
import java.util.List;

public class ImportStatement extends TreeNode {
    private String source; // The source of the import (e.g., "module")
    private String defaultImport; // Default import (e.g., `import Foo from "module";`)
    private ImportSpecifier.Specifier wildcardImport; // Wildcard import (e.g., `import * as Bar from "module";`)
    private List<ImportSpecifier> namedImports; // List of named imports

    public ImportStatement() {
        this.namedImports = new ArrayList<>();
    }

    // Getters and Setters
    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDefaultImport() {
        return defaultImport;
    }

    public void setDefaultImport(String defaultImport) {
        this.defaultImport = defaultImport;
    }

    public ImportSpecifier.Specifier getWildcardImport() {
        return wildcardImport;
    }

    public void setWildcardImport(ImportSpecifier.Specifier wildcardImport) {
        this.wildcardImport = wildcardImport;
    }

    public List<ImportSpecifier> getNamedImports() {
        return namedImports;
    }

    public void addNamedImport(ImportSpecifier namedImport) {
        this.namedImports.add(namedImport);
    }

    @Override
    public String toString() {
        return "\nImportStatement{" +
                "source='" + source + '\'' +
                (defaultImport != null ?  defaultImport + '\'' : "") +
                (wildcardImport != null ?  wildcardImport : "") +
                (!namedImports.isEmpty() ?  namedImports : "") +
                '}';
    }
    @Override
    public String generateCode() {
        List<String> parts = new ArrayList<>();

        // default import
        if (defaultImport != null && !defaultImport.isEmpty()) {
            parts.add(defaultImport);
        }

        // wildcard import (e.g., * as Utils)
        if (wildcardImport != null) {
            String alias = wildcardImport.getAlias();
            if (alias != null && !alias.isEmpty()) {
                parts.add("* as " + alias);
            }
        }

        // named imports (e.g., { A, B as AliasB })
        List<String> namedGroups = new ArrayList<>();
        for (ImportSpecifier specifier : namedImports) {
            String group = specifier.generateCode().trim();
            if (!group.isEmpty()) {
                namedGroups.add(group);
            }
        }
        if (!namedGroups.isEmpty()) {
            parts.add("{ " + String.join(", ", namedGroups) + " }");
        }

        // assemble final import statement
        if (parts.isEmpty() || source == null || source.isEmpty()) {
            return ""; // لا توليد إذا لم يكن هناك محتوى أو مصدر
        }

        return "import " + String.join(", ", parts) + " from \"" + source + "\";";
    }
}
