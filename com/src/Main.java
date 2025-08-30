
import AST.Program;
import AST.TreeNode;
import HtmlAST.*;
import AST.CodeGeneration;
import Symbol.ErrorLogger;
import antlr.AngularLexer;
import antlr.AngularParser;
import org.antlr.v4.codegen.CodeGenerator;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.Tree;
import visitor.BaseVisitor;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

import static AST.utility.collectAllNodes;
import static org.antlr.v4.runtime.CharStreams.fromFileName;

public class Main {


    static void printAST(File file) throws IOException {
        // 🧹 مسح الأخطاء السابقة
        ErrorLogger.clear();

        String source = file.getPath();
        CharStream cs = fromFileName(source);
        AngularLexer lexer = new AngularLexer(cs);
        CommonTokenStream token = new CommonTokenStream(lexer);
        AngularParser parser = new AngularParser(token);
        ParseTree tree = parser.program();

        Program program = (Program) new BaseVisitor().visit(tree);

        // ✅ إذا وُجدت أخطاء بعد الزيارة، اطبعها وأوقف التنفيذ
        if (ErrorLogger.hasErrors()) {
            ErrorLogger.printErrors();
            System.err.println("❌ Semantic errors found. Halting AST generation.");
            System.exit(1);
        }

        System.out.println("The Parser Output for " + file.getName() + " :");
        System.out.println(program);
    }

    static void getTests(String path) throws IOException {
        File inputFile = new File(path);
        if (!inputFile.exists() || !inputFile.isFile()) {
            System.err.println("⚠️ File does not exist or is not a file: " + path);
            return;
        }
        if (!inputFile.getName().endsWith(".ts")) {
            System.err.println("⚠️ Unsupported file type (only .ts allowed): " + inputFile.getName());
            return;
        }
        printAST(inputFile);
    }


    public static void main(String[] args) throws IOException {

        //getTests("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\src\\Tests\\src\\product.component.ts");
        //  getTests("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\app.component.ts");
        // يمكنك لاحقًا إعادة تفعيل تحليل مجلد كامل
        // getTests("C:\\Users\\User\\Desktop\\compiler_semantic\\src\\Tests");
      /*  ComponentRegistry registry = new ComponentRegistry();
        registry.loadAllComponents();

        ComponentAst addProduct = registry.getComponent("add-product");
        String htmlCode = addProduct.htmlAst.generateCode();
        String cssCode = addProduct.cssAst.generateCode();
        HtmlUtils.saveAndOpenHtml(htmlCode,"addProduct");*/
/////////////////////////////////////////////////////////توليد واجهة واحدة
              /* try {
                    // 1. الحصول على الجذر
                    HtmlDocument root = ASTManager.getRoot(); // ✔ النوع الصحيح

                    // 2. دمج الكود داخل القالب مباشرة باستخدام الجذر
                  // CodeGeneration renderer = new CodeGeneration("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\add-product.html");
                   CodeGeneration renderer = new CodeGeneration("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\app.component.html","C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\app.component.css","C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\app.component.ts");

                   String finalHtml = renderer.render(root); // ✔ HtmlDocument يرث من TreeNode

                    // 3. حفظ الملف النهائي
                    renderer.writeToFile("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\output.html", finalHtml);
// ✅ فتح الملف في المتصفح بعد حفظه
                   File htmlFile = new File("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\output.html");
                   if (htmlFile.exists()) {
                       java.awt.Desktop.getDesktop().browse(htmlFile.toURI());
                   }
                    System.out.println("✅ تم توليد الملف بنجاح!");
                } catch (IOException e) {
                    System.err.println("❌ خطأ أثناء توليد الملف: " + e.getMessage());
                }*/
      /*  CodeGeneration generator = new CodeGeneration();

        generator.generate(.getRoot() , "C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\output.html");

       */
////////////////////////////////////////////////تجريب تجميع كم عقدة وترتيبها بملف
                // إنشاء محتوى عنصر <head>
         /*       HtmlContent headContent = new HtmlContent();
                headContent.addHtmlElement(new HtmlElement("title", new HtmlChardata("موقعي الشخصي")));

                // إنشاء عنصر <head>
                HtmlElement head = new HtmlElement("head", headContent);

                // إنشاء محتوى عنصر <body>
                HtmlContent bodyContent = new HtmlContent();
                bodyContent.addHtmlElement(new HtmlElement("h1", new HtmlChardata("مرحبًا بك في موقعي!")));
                bodyContent.addHtmlElement(new HtmlElement("p", new HtmlChardata("هذا مثال على توليد HTML من AST.")));
                bodyContent.addHtmlComment(new HtmlComment("هذا تعليق داخل الصفحة"));
                bodyContent.addCdata(new CDATA("بيانات خاصة لا تُفسّر كـ HTML"));

                // إنشاء عنصر <body>
                HtmlElement body = new HtmlElement("body", bodyContent);

                // إنشاء المستند الكامل
                HtmlDocument document = new HtmlDocument(List.of(head, body));

                // توليد الكود النهائي
                CodeGeneration generator = new CodeGeneration(document);
                generator.generate("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\output.html"); // اسم الملف الناتج
        File htmlFile = new File("C:\\Users\\User\\Desktop\\مشروع كوبايلر\\rania\\com\\templates\\output.html");
        if (htmlFile.exists()) {
            java.awt.Desktop.getDesktop().browse(htmlFile.toURI());
        }*/
  /////////////////////////////////
        // 1. سكربت أولي قبل XML
        ScriptletOrSeaWs preXml = new ScriptletOrSeaWs("<!-- سكربت أولي -->");

// 2. عنصر <style>
        Style style = new Style("body { background-color: #f0f0f0; }", false);
        HtmlElement styleElement = new HtmlElement();
        styleElement.setTagName("style");
        styleElement.setStyleContent(style);
        styleElement.setClosingTagName("style");

// 3. عنصر <script>
        Script script = new Script("console.log('Hello from AST');", false);
        HtmlElement scriptElement = new HtmlElement();
        scriptElement.setTagName("script");
        scriptElement.setScriptContent(script);
        scriptElement.setClosingTagName("script");

// 4. عنصر <div> يحتوي على نص وتعليق وCDATA
        HtmlChardata text = new HtmlChardata("مرحبًا بك في الصفحة");
        HtmlComment comment = new HtmlComment("هذا تعليق داخلي");
        CDATA cdata = new CDATA("بيانات حساسة");

        HtmlContent divContent = new HtmlContent();
        divContent.addChardata(text);
        divContent.addHtmlComment(comment);
        divContent.addCdata(cdata);

        HtmlAttribute classAttr = new HtmlAttribute("class", "container");
        HtmlElement div = new HtmlElement("div", divContent);
        div.setAttributes(List.of(classAttr));
        div.setClosingTagName("div");

// 5. عنصر HtmlMisc قبل وبعد العنصر
        HtmlMisc preMisc = new HtmlMisc(" ", true); // مسافة بيضاء
        HtmlMisc postMisc = new HtmlMisc("تعليق بعد العنصر"); // تعليق

        HtmlElements htmlElements = new HtmlElements();
        htmlElements.setHtmlElement(div);
        htmlElements.addPreMisc(preMisc);
        htmlElements.addPostMisc(postMisc);

// 6. تجميع كل العناصر في HtmlDocument
        HtmlDocument document = new HtmlDocument();
        document.addPreXmlScriptlets(preXml);
        document.setHtmlElements(htmlElements);
        document.setHtmlElements(new HtmlElements() {{ setHtmlElement(scriptElement); }});
        document.setHtmlElements(new HtmlElements() {{ setHtmlElement(styleElement); }});
        String htmlOutput = document.generateCode();
       // System.out.println(htmlOutput);
        CodeGeneration codehtml=new CodeGeneration();
        codehtml.generate(htmlOutput);

///////////////

                HtmlDocument ast = PageBuilder.buildFullPage(); // تبنين الشجرة هنا
        ASTNodeFactory generator = new ASTNodeFactory(ast);
                generator.generateFile(); // توليد الملف النهائي
        //////////////////


                HtmlDocument asta = PageBuilder.buildFullPage(); // تبنين الشجرة هنا
        ASTNodeFactory generat = new ASTNodeFactory(asta);
                generat.generateFile(); // توليد الملف النهائي
            }
        }





