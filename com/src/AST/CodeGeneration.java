package AST;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CodeGeneration{



        public static void generate(String document) {
            try (FileWriter writer = new FileWriter("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\output.html")) {
                writer.write(document);
                System.out.println("code generation ok");

                // فتح الملف تلقائيًا في المتصفح
                File htmlFile = new File("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\output.html");
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().browse(htmlFile.toURI());
                }

            } catch (IOException e) {
                System.err.println("خطأ أثناء حفظ الملف: " + e.getMessage());
            }
        }

    }
