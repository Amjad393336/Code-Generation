package utils;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class TemplateLoader {

    private static final String TEMPLATE_PATH = "com/templates/";

    public static String loadTemplate(String fileName) {
        try {
            return Files.readString(Paths.get(TEMPLATE_PATH + fileName));
        } catch (IOException e) {
            System.err.println("خطأ في تحميل القالب: " + fileName);
            e.printStackTrace();
            return "";
        }
    }

    // واجهات محددة
    public static String loadAddProductTemplate() {
        return loadTemplate("add-product.html");
    }

    public static String loadEditProductTemplate() {
        return loadTemplate("edit-product.html");
    }

    public static String loadProductListTemplate() {
        return loadTemplate("product-list.html");
    }

    public static String loadProductDetailsTemplate() {
        return loadTemplate("product-details.html");
    }

    public static String loadHomeTemplate() {
        return loadTemplate("home.html");
    }

    public static String loadAppComponentTemplate() {
        return loadTemplate("app.component.html");
    }

    public static String loadAppTemplate() {
        return loadTemplate("app.html");
    }

    // يمكنكِ إضافة دوال أخرى حسب الحاجة
}