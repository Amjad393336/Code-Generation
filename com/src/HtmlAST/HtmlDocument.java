package HtmlAST;

import AST.TreeNode;
import java.util.ArrayList;
import java.util.List;

public class HtmlDocument extends TreeNode {
    private List<ScriptletOrSeaWs> preXmlScriptlets = new ArrayList<>();
    private String xmlDeclaration;
    private List<ScriptletOrSeaWs> preDtdScriptlets = new ArrayList<>();
    private String dtdDeclaration;
    private List<ScriptletOrSeaWs> postDtdScriptlets = new ArrayList<>();
    private List<HtmlElements> htmlElements = new ArrayList<>();

    public void addPreXmlScriptlets(ScriptletOrSeaWs preXmlScriptlet) {
        preXmlScriptlets.add(preXmlScriptlet);
    }



    public String getXmlDeclaration() {
        return xmlDeclaration;
    }

    public void setXmlDeclaration(String xmlDeclaration) {
        this.xmlDeclaration = xmlDeclaration;
    }



    public void setPreDtdScriptlets(ScriptletOrSeaWs preDtdScriptlet) {
        this.preDtdScriptlets.add(  preDtdScriptlet);
    }

    public String getDtdDeclaration() {
        return dtdDeclaration;
    }

    public void setDtdDeclaration(String dtdDeclaration) {
        this.dtdDeclaration = dtdDeclaration;
    }


    public void setPostDtdScriptlets(ScriptletOrSeaWs postDtdScriptlet) {
        this.postDtdScriptlets.add( postDtdScriptlet);
    }
   /* public void setHtmlElements(HtmlElement root) {
        HtmlElements wrapper = new HtmlElements();
        wrapper.addChild(root); // تأكدي أن HtmlElements يدعم addChild
        this.htmlElements.add(wrapper);
    }*/
    public void setHtmlElements(HtmlElements htmlElement) {
        this.htmlElements.add(htmlElement) ;
    }

    @Override
    public String toString() {
        return "HtmlDocument{" +
                "preXmlScriptlets=" + preXmlScriptlets +
                ", xmlDeclaration='" + xmlDeclaration + '\'' +
                ", preDtdScriptlets=" + preDtdScriptlets +
                ", dtdDeclaration='" + dtdDeclaration + '\'' +
                ", postDtdScriptlets=" + postDtdScriptlets +
                ", htmlElements=" + htmlElements +
                '}';
    }

@Override
    public  String generateCode() {
        StringBuilder code = new StringBuilder();

        for (ScriptletOrSeaWs scriptlet : preXmlScriptlets) {
            code.append(scriptlet.generateCode()).append("\n");
        }

        if (xmlDeclaration != null && !xmlDeclaration.isEmpty()) {
            code.append(xmlDeclaration).append("\n");
        }

        for (ScriptletOrSeaWs scriptlet : preDtdScriptlets) {
            code.append(scriptlet.generateCode()).append("\n");
        }

        if (dtdDeclaration != null && !dtdDeclaration.isEmpty()) {
            code.append(dtdDeclaration).append("\n");
        }

        for (ScriptletOrSeaWs scriptlet : postDtdScriptlets) {
            code.append(scriptlet.generateCode()).append("\n");
        }


        for (HtmlElements element : htmlElements) {
            code.append(element.generateCode()).append("\n");
        }

        return code.toString().trim();
    }
    public String toHtml() {
        StringBuilder html = new StringBuilder();

        // سكربتات قبل XML
        for (ScriptletOrSeaWs scriptlet : preXmlScriptlets) {
            html.append(scriptlet.generateCode()).append("\n");
        }

        // التصريح XML
        if (xmlDeclaration != null && !xmlDeclaration.isEmpty()) {
            html.append(xmlDeclaration).append("\n");
        }

        // سكربتات قبل DTD
        for (ScriptletOrSeaWs scriptlet : preDtdScriptlets) {
            html.append(scriptlet.generateCode()).append("\n");
        }

        // التصريح DTD
        if (dtdDeclaration != null && !dtdDeclaration.isEmpty()) {
            html.append(dtdDeclaration).append("\n");
        }

        // سكربتات بعد DTD
        for (ScriptletOrSeaWs scriptlet : postDtdScriptlets) {
            html.append(scriptlet.generateCode()).append("\n");
        }

        // العناصر الرئيسية
        for (HtmlElements element : htmlElements) {
            html.append(element.generateCode()).append("\n");
        }

        return html.toString().trim();
    }

    }
