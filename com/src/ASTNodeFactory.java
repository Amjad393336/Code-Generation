import java.io.FileWriter;
import java.io.IOException;

import HtmlAST.*;

public class ASTNodeFactory {


    String filename;
    HtmlDocument ast;

    public ASTNodeFactory(HtmlDocument ast) {
        this.filename = "generated_code.html";
        this.ast = ast;
    }

    public void generateFile() {
        String rawCode = ast.generateCode();
        String escapedCode = escapeHtml(rawCode);

        String html = "<!DOCTYPE html>\n<html>\n<head><title>Generated Code</title></head>\n<body>\n";
        html += "<h2>الكود الناتج من AST:</h2>\n";
        html += "<pre>" + escapedCode + "</pre>\n";
        html += "</body>\n</html>";

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(html);
            System.out.println("✅ تم توليد الملف: " + filename);
            java.awt.Desktop.getDesktop().browse(new java.io.File(filename).toURI());
        } catch (IOException e) {
            System.err.println("❌ خطأ أثناء توليد الملف: " + e.getMessage());
        }
    }

    private String escapeHtml(String code) {
        return code
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }
}