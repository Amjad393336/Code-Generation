package Symbol;

import java.util.*;

public class IncorrectDecoratorUsageTable {

    // جدول يحدد أنواع العناصر التي يُسمح لكل ديكوريتور أن يُستخدم عليها
    private static final Map<String, Set<String>> validTargets = new HashMap<>();

    static {
        validTargets.put("@Output", new HashSet<>(Arrays.asList("property")));
        validTargets.put("@Input", new HashSet<>(Arrays.asList("property")));
        validTargets.put("@Component", new HashSet<>(Arrays.asList("class")));
        validTargets.put("@Injectable", new HashSet<>(Arrays.asList("class")));
        validTargets.put("@Directive", new HashSet<>(Arrays.asList("class")));
        validTargets.put("@HostListener", new HashSet<>(Arrays.asList("method")));
        // أضف المزيد حسب الحاجة
    }

    /**
     * تحقق من صلاحية استخدام ديكوريتور معين بناءً على نوع العنصر
     * @param decorator اسم الديكوريتور (مثل "@Output")
     * @param targetType نوع العنصر (property, method, class, constructor...)
     * @param name اسم العنصر (لأغراض الإبلاغ)
     * @param line رقم السطر في الملف
     */
    public void checkDecoratorUsage(String decorator, String targetType, String name, int line) {
        if (validTargets.containsKey(decorator)) {
            Set<String> allowed = validTargets.get(decorator);
            if (!allowed.contains(targetType)) {
                String message = "Semantic Error: Line " + line + ": " + decorator +
                        " used on invalid target '" + name + "' (expected: " + allowed + ")";
                ErrorLogger.log(message);
            }
        }
    }

    // ✅ دالة لإضافة أخطاء مخصصة من خارج الجدول
    public void addError(String message) {
        ErrorLogger.log("Semantic Error: " + message);
    }

    // لم تعد هناك حاجة لقائمة الأخطاء أو الطباعة
}
