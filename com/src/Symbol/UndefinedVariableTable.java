package Symbol;



import java.util.*;

public class UndefinedVariableTable {

    private final Map<String, Integer> defined = new HashMap<>(); // name -> declaration line

    // الكلمات أو الأنواع المعرفة مسبقًا في TypeScript / Angular
    private static final Set<String> predefined = new HashSet<>(Arrays.asList(
            "any", "string", "number", "boolean",
            "EventEmitter", "NgClass", "NgFor",
            "Component", "Output", "Input"  , "emit"
    ));

    /** سجّل تعريف الاسم في السطر line */
    public void define(String name, int line) {
        defined.put(name, line);
    }

    /** افحص استخدام name في السطر line */
    public void checkUsage(String name, int line) {
        if (!defined.containsKey(name) && !predefined.contains(name)) {
            String msg = "Semantic Error: Line " + line + ": undefined variable '" + name + "'";
            ErrorLogger.log(msg);
        }
    }
}
