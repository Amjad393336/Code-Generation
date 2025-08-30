import HtmlAST.*;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class PageBuilder {


        public static HtmlDocument buildFullPage() {
            HtmlElement head = buildHead();
            HtmlElement nav = buildNavigation();
            HtmlElement content = buildMainContent();
            HtmlElement footer = buildFooter();

            HtmlContent bodyContent = new HtmlContent();
            bodyContent.addHtmlElement(nav);
            bodyContent.addHtmlElement(content);
            bodyContent.addHtmlElement(footer);

            HtmlElement body = new HtmlElement("body", bodyContent);
            body.setClosingTagName("body");

            HtmlContent htmlContent = new HtmlContent();
            htmlContent.addHtmlElement(head);
            htmlContent.addHtmlElement(body);

            HtmlElement html = new HtmlElement("html", htmlContent);
            html.setClosingTagName("html");

            HtmlElements elements = new HtmlElements();
            elements.setHtmlElement(html);

            HtmlDocument document = new HtmlDocument();
            document.setXmlDeclaration("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            document.setDtdDeclaration("<!DOCTYPE html>");
            document.setHtmlElements(elements);
            // ✨ حفظ وفتح الصفحة تلقائيًا
            try {
                String htmlText = document.toHtml(); // تأكدي أن هذه الدالة موجودة
                File file = new File("output.html");
                try (FileWriter writer = new FileWriter(file)) {
                    writer.write(htmlText);
                }

                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().browse(file.toURI());
                } else {
                    System.out.println("فتح المتصفح غير مدعوم على هذا النظام.");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            return document;
        }

        public static HtmlElement buildHead() {
            HtmlContent headContent = new HtmlContent();

            HtmlElement title = new HtmlElement("title");
            title.setContent(new HtmlContent(List.of(new HtmlChardata("My Page"))));
            title.setClosingTagName("title");

            HtmlElement link = new HtmlElement("link");
            link.setAttributes(List.of(
                    new HtmlAttribute("rel", "stylesheet"),
                    new HtmlAttribute("href", "style.css")
            ));
            link.setSelfClosing(true);

            headContent.addHtmlElement(title);
            headContent.addHtmlElement(link);

            HtmlElement head = new HtmlElement("head", headContent);
            head.setClosingTagName("head");

            return head;
        }

        public static HtmlElement buildNavigation() {
            HtmlContent navContent = new HtmlContent();
            navContent.addChardata(new HtmlChardata(
                    "<ul>" +
                            "<li><a href=\"#\">Home</a></li>" +
                            "<li><a href=\"#\">About</a></li>" +
                            "<li><a href=\"#\">Contact</a></li>" +
                            "</ul>"
            ));

            HtmlElement nav = new HtmlElement("nav", navContent);
            nav.setClosingTagName("nav");

            return nav;
        }

        public static HtmlElement buildMainContent() {
            HtmlContent content = new HtmlContent();
            content.addHtmlComment(new HtmlComment("هذا تعليق داخلي"));
            content.addChardata(new HtmlChardata("مرحبًا بك في الصفحة"));
            content.addCdata(new CDATA("بيانات حساسة"));

            HtmlElement div = new HtmlElement("div", content);
            div.setAttributes(List.of(new HtmlAttribute("class", "container")));
            div.setClosingTagName("div");

            return div;
        }

        public static HtmlElement buildFooter() {
            HtmlContent footerContent = new HtmlContent();

            footerContent.addChardata(new HtmlChardata(
                    "<div class='footer'>" +
                            "<p>© 2025 My Website</p>" +
                            "<ul>" +
                            "<li><a href='/terms'>Terms</a></li>" +
                            "<li><a href='/privacy'>Privacy</a></li>" +
                            "</ul>" +
                            "</div>"
            ));

            HtmlElement footer = new HtmlElement("footer", footerContent);
            footer.setClosingTagName("footer");

            return footer;
        }
    }