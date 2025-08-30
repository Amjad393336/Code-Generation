package Symbol;

public class TypeMismatchTable {

    /**
     * افحص تعارض النوع عند إسناد assignedType
     * إلى متغير varName المعرّف بنوع declaredType في السطر line
     */
    public void checkAssignment(String varName, String declaredType, String assignedType, int line) {
        if (!declaredType.equals(assignedType)) {
            String msg = "Semantic Error: Line " + line + ": type mismatch for '" + varName +
                    "': " + declaredType + " cannot be assigned from " + assignedType;
            // استدعاء تسجيل الخطأ في ملف نصي
            ErrorLogger.log(msg);
        }
    }
}
