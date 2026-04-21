package com.recipes.util;

import net.sf.saxon.s9api.*;

import javax.xml.transform.stream.StreamSource;
import java.io.File;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// i use saxon here because java's built in library doesn t support xquery at all
// saxon gives me xquery, xpath 2.0 and xslt 2.0 support
public class XQueryUtil {

    private static final Processor PROCESSOR = new Processor(false);

    // runs an xquery string against the xml files, i pass the file path and filter values as external variables
    // returns a list of matching xml nodes
    public static List<XdmItem> executeXQuery(String query, Map<String, String> stringVars)
            throws SaxonApiException {
        XQueryCompiler compiler = PROCESSOR.newXQueryCompiler();
        XQueryExecutable exe = compiler.compile(query);
        XQueryEvaluator eval = exe.load();
        for (Map.Entry<String, String> e : stringVars.entrySet()) {
            eval.setExternalVariable(new QName(e.getKey()), new XdmAtomicValue(e.getValue()));
        }
        List<XdmItem> results = new ArrayList<>();
        for (XdmItem item : eval) {
            results.add(item);
        }
        return results;
    }

    // loads an xml file into a saxon document so i can run xpath on it
    public static XdmNode buildDocument(File file) throws SaxonApiException {
        DocumentBuilder builder = PROCESSOR.newDocumentBuilder();
        return builder.build(file);
    }

    // evaluates an xpath expression on a document, i also support passing variables into the expression
    // for example i use this to find a recipe by its id: /recipes/recipe[@id = $rid]
    public static XdmValue evaluateXPath(XdmNode doc, String xpath,
                                         Map<String, String> varBindings)
            throws SaxonApiException {
        XPathCompiler compiler = PROCESSOR.newXPathCompiler();
        for (String name : varBindings.keySet()) {
            compiler.declareVariable(new QName(name));
        }
        XPathSelector selector = compiler.compile(xpath).load();
        for (Map.Entry<String, String> e : varBindings.entrySet()) {
            selector.setVariable(new QName(e.getKey()), new XdmAtomicValue(e.getValue()));
        }
        selector.setContextItem(doc);
        return selector.evaluate();
    }

    // applies an xslt stylesheet to an xml file and returns the result as an html string
    // i pass parameters like userSkillLevel and contextPath so the xsl can use them
    public static String applyXslt(File xmlFile, File xslFile, Map<String, String> params)
            throws SaxonApiException {
        XsltCompiler compiler = PROCESSOR.newXsltCompiler();
        XsltExecutable exe = compiler.compile(new StreamSource(xslFile));
        Xslt30Transformer transformer = exe.load30();

        if (params != null) {
            java.util.Map<QName, XdmValue> xsltParams = new java.util.HashMap<>();
            for (Map.Entry<String, String> e : params.entrySet()) {
                xsltParams.put(new QName(e.getKey()), new XdmAtomicValue(e.getValue()));
            }
            transformer.setStylesheetParameters(xsltParams);
        }

        StringWriter sw = new StringWriter();
        Serializer dest = PROCESSOR.newSerializer(sw);
        dest.setOutputProperty(Serializer.Property.METHOD, "html");
        dest.setOutputProperty(Serializer.Property.ENCODING, "UTF-8");
        transformer.applyTemplates(new StreamSource(xmlFile), dest);
        return sw.toString();
    }
}
