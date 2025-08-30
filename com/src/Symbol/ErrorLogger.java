package Symbol;

import java.io.*;

public class ErrorLogger {

    private static final String FILE_PATH = "semantic_errors.txt";

    // ✏️ أضف رسالة خطأ إلى نهاية الملف
    public static void log(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(message);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("❌ Failed to write error to file: " + e.getMessage());
        }
    }

    // 🧹 مسح محتوى ملف الأخطاء بالكامل
    public static void clear() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write(""); // إفراغ الملف
        } catch (IOException e) {
            System.err.println("❌ Failed to clear error file: " + e.getMessage());
        }
    }

    // ✅ تحقق مما إذا كان هناك أخطاء في الملف
    public static boolean hasErrors() {
        File file = new File(FILE_PATH);
        return file.exists() && file.length() > 0;
    }

    // ✅ طباعة كل الأخطاء من الملف إلى stderr
    public static void printErrors() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.err.println(line);
            }
        } catch (IOException e) {
            System.err.println("❌ Failed to read error file: " + e.getMessage());
        }
    }
}
