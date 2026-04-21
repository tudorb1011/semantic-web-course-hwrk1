package com.recipes.servlet;

import com.recipes.util.XMLUtil;
import com.recipes.util.XQueryUtil;
import net.sf.saxon.s9api.XdmItem;
import net.sf.saxon.s9api.XdmNode;
import org.w3c.dom.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

// this servlet handles both recommendation requirements
// first i recommend by skill level only, then by skill level + preferred cuisine
// both queries use xquery and always work with the first user in users.xml
@WebServlet("/recommend")
public class RecommendServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String dataDir   = getServletContext().getRealPath("/WEB-INF/data");
        File recipesFile = new File(dataDir, "recipes.xml");
        File usersFile   = new File(dataDir, "users.xml");

        // read the first user s data so i can use it in both xquery queries
        String userName = "Unknown", skill = "Beginner", cuisine = "Italian";
        try {
            Document usersDoc = XMLUtil.parseXML(usersFile);
            NodeList users = usersDoc.getElementsByTagName("user");
            if (users.getLength() > 0) {
                Element u = (Element) users.item(0);
                userName = u.getElementsByTagName("name").item(0).getTextContent()
                         + " " + u.getElementsByTagName("surname").item(0).getTextContent();
                skill    = u.getElementsByTagName("cookingSkillLevel").item(0).getTextContent();
                cuisine  = u.getElementsByTagName("preferredCuisineType").item(0).getTextContent();
            }
        } catch (Exception e) {
            req.setAttribute("error", "Could not load user: " + e.getMessage());
        }

        // i pass the file path as a uri so xquery can open it with doc()
        String recipesUri = recipesFile.toURI().toString();

        // xquery to get recipes where difficulty matches the user s skill level
        String queryBySkill =
            "declare variable $recipesUri as xs:string external; " +
            "declare variable $skill     as xs:string external; " +
            "for $r in doc($recipesUri)/recipes/recipe " +
            "where $r/difficultyLevel = $skill " +
            "return $r";

        List<Map<String, String>> bySkill = new ArrayList<>();
        try {
            Map<String, String> vars = new HashMap<>();
            vars.put("recipesUri", recipesUri);
            vars.put("skill",      skill);
            for (XdmItem item : XQueryUtil.executeXQuery(queryBySkill, vars)) {
                bySkill.add(extractRecipe((XdmNode) item));
            }
        } catch (Exception e) {
            req.setAttribute("error6", "XQuery error: " + e.getMessage());
        }

        // xquery to get recipes where difficulty matches AND cuisine type matches
        String queryBySkillAndCuisine =
            "declare variable $recipesUri as xs:string external; " +
            "declare variable $skill      as xs:string external; " +
            "declare variable $cuisine    as xs:string external; " +
            "for $r in doc($recipesUri)/recipes/recipe " +
            "where $r/difficultyLevel = $skill " +
            "  and $r/cuisineTypes/cuisineType = $cuisine " +
            "return $r";

        List<Map<String, String>> bySkillAndCuisine = new ArrayList<>();
        try {
            Map<String, String> vars = new HashMap<>();
            vars.put("recipesUri", recipesUri);
            vars.put("skill",      skill);
            vars.put("cuisine",    cuisine);
            for (XdmItem item : XQueryUtil.executeXQuery(queryBySkillAndCuisine, vars)) {
                bySkillAndCuisine.add(extractRecipe((XdmNode) item));
            }
        } catch (Exception e) {
            req.setAttribute("error7", "XQuery error: " + e.getMessage());
        }

        req.setAttribute("userName",          userName);
        req.setAttribute("userSkill",         skill);
        req.setAttribute("userCuisine",       cuisine);
        req.setAttribute("bySkill",           bySkill);
        req.setAttribute("bySkillAndCuisine", bySkillAndCuisine);
        req.getRequestDispatcher("/WEB-INF/jsp/recommend.jsp").forward(req, resp);
    }

    // extracts the fields i need from an xdm node returned by xquery into a simple map
    private Map<String, String> extractRecipe(XdmNode node) throws Exception {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("id",         node.attribute("id") != null ? node.attribute("id") : "");
        m.put("title",      childText(node, "title"));
        m.put("difficulty", childText(node, "difficultyLevel"));
        m.put("cuisine1",   nthChildText(node, "cuisineType", 0));
        m.put("cuisine2",   nthChildText(node, "cuisineType", 1));
        return m;
    }

    // finds the text content of a direct child element by name
    private String childText(XdmNode node, String name) throws Exception {
        for (XdmNode child : node.children()) {
            if (child.getNodeName() != null && name.equals(child.getNodeName().getLocalName())) {
                return child.getStringValue();
            }
        }
        return "";
    }

    // same but returns the nth occurrence, i use this to get cuisine1 and cuisine2
    private String nthChildText(XdmNode node, String name, int index) throws Exception {
        int count = 0;
        for (XdmNode child : flatten(node)) {
            if (child.getNodeName() != null && name.equals(child.getNodeName().getLocalName())) {
                if (count == index) return child.getStringValue();
                count++;
            }
        }
        return "";
    }

    // flattens the node tree so i can search through all descendants not just direct children
    private List<XdmNode> flatten(XdmNode root) {
        List<XdmNode> result = new ArrayList<>();
        for (XdmNode child : root.children()) {
            result.add(child);
            result.addAll(flatten(child));
        }
        return result;
    }
}
