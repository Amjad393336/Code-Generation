package Symbol;

public class MissingReturnTable {

    /**
     * تحقق من وجود return في دالة حسب نوع الإرجاع
     * @param methodName اسم الدالة
     * @param returnType نوع الإرجاع المعلن
     * @param hasReturn هل تم اكتشاف وجود return في الجسم
     * @param line رقم السطر في الملف
     */
    public void checkMethodReturn(String methodName, String returnType, boolean hasReturn, int line) {
        // نعتبر void و any لا يحتاجون return
        if (returnType == null || returnType.equals("void")) {
            // لا يتطلب وجود return
            return;
        }
            if (!hasReturn) {
                String msg = "Semantic Error: Line " + line + ": missing return statement in method '" + methodName + "' with return type '" + returnType + "'";
                ErrorLogger.log(msg);
            }

    }


}
