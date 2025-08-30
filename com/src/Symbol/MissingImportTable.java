package Symbol;

import java.util.*;

public class MissingImportTable {
    private final Set<String> importedClasses = new HashSet<>();

    /** سجل الكلاسات التي تم استيرادها بشكل صريح */
    public void addImport(String className) {
        importedClasses.add(className);
    }

    /** تحقق من استخدام كلاس، وإذا لم يكن مستوردًا أضف خطأ */
    public void checkTypeUsed(String className, int line) {
        // تجاهل الأنواع الأساسية أو المعرفة مسبقًا
        Set<String> predefined = new HashSet<>(Arrays.asList(
                "any", "string", "number", "boolean",
                "void", "Object", "let", "const", "var", "function",
                "if", "else", "return", "for", "while", "true",
                "false", "null", "undefined" , "emit"
        ));

        if (!importedClasses.contains(className) && !predefined.contains(className)) {
            String error = "Semantic Error: Line " + line + ": missing import for class '" + className + "'";
            ErrorLogger.log(error);
        }
    }

}
