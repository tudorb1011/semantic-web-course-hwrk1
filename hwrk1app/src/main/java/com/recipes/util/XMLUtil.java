package com.recipes.util;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.File;

public class XMLUtil {

    // i use this to load an xml file into memory as a dom document so i can work with it in java
    // i also disable dtd loading here because otherwise the parser tries to fetch the dtd file and crashes
    public static Document parseXML(File file) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        factory.setFeature("http://xml.org/sax/features/validation", false);
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(file);
    }

    // after i modify the dom document in memory i use this to save it back to the xml file
    public static void writeXML(Document doc, File file) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer t = tf.newTransformer();
        t.setOutputProperty(OutputKeys.INDENT, "yes");
        t.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        t.transform(new DOMSource(doc), new StreamResult(file));
    }

    // i use this to check if a users.xml file is valid against the xsd schema
    // returns null if everything is fine, or an error message if something is wrong
    public static String validateAgainstXSD(File xmlFile, File xsdFile) {
        try {
            SchemaFactory sf = SchemaFactory.newInstance(javax.xml.XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = sf.newSchema(xsdFile);
            Validator validator = schema.newValidator();
            validator.validate(new javax.xml.transform.stream.StreamSource(xmlFile));
            return null;
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    // i use this to generate a new id when adding a recipe or user
    // it just finds the highest existing id and adds 1
    public static int nextId(Document doc, String tagName) {
        NodeList nodes = doc.getElementsByTagName(tagName);
        int max = 0;
        for (int i = 0; i < nodes.getLength(); i++) {
            Element el = (Element) nodes.item(i);
            try {
                int id = Integer.parseInt(el.getAttribute("id"));
                if (id > max) max = id;
            } catch (NumberFormatException ignored) {}
        }
        return max + 1;
    }
}
