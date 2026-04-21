package com.recipes.servlet;

import com.recipes.util.XQueryUtil;
import net.sf.saxon.s9api.XdmItem;
import net.sf.saxon.s9api.XdmNode;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

// the user picks a cuisine type from the dropdown and i use xquery to find all matching recipes
@WebServlet("/filter-cuisine")
public class FilterCuisineServlet extends HttpServlet {

    private static final List<String> CUISINES = Arrays.asList(
            "Italian", "European", "Asian", "Mexican", "French", "American",
            "Mediterranean", "Indian", "Japanese", "Chinese", "Greek",
            "Spanish", "Thai", "Middle Eastern", "British"
    );

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("cuisines", CUISINES);

        String selected = req.getParameter("cuisine");

        // if no cuisine was selected just show the empty form
        if (selected == null || selected.isBlank() || !CUISINES.contains(selected)) {
            req.getRequestDispatcher("/WEB-INF/jsp/filter-cuisine.jsp").forward(req, resp);
            return;
        }

        String dataDir    = getServletContext().getRealPath("/WEB-INF/data");
        File recipesFile  = new File(dataDir, "recipes.xml");
        String recipesUri = recipesFile.toURI().toString();

        // xquery that returns all recipes where either of the two cuisine types matches the selection
        String query =
            "declare variable $recipesUri as xs:string external; " +
            "declare variable $cuisine    as xs:string external; " +
            "for $r in doc($recipesUri)/recipes/recipe " +
            "where $r/cuisineTypes/cuisineType = $cuisine " +
            "return $r";

        List<Map<String, String>> results = new ArrayList<>();
        try {
            Map<String, String> vars = new HashMap<>();
            vars.put("recipesUri", recipesUri);
            vars.put("cuisine",    selected);
            for (XdmItem item : XQueryUtil.executeXQuery(query, vars)) {
                results.add(extractRecipe((XdmNode) item));
            }
        } catch (Exception e) {
            req.setAttribute("error", "XQuery error: " + e.getMessage());
        }

        req.setAttribute("selected", selected);
        req.setAttribute("results",  results);
        req.getRequestDispatcher("/WEB-INF/jsp/filter-cuisine.jsp").forward(req, resp);
    }

    // extracts the fields i need from an xdm node into a simple map for the jsp
    private Map<String, String> extractRecipe(XdmNode node) throws Exception {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("id",         node.attribute("id") != null ? node.attribute("id") : "");
        m.put("title",      childText(node, "title"));
        m.put("difficulty", childText(node, "difficultyLevel"));
        m.put("cuisine1",   nthCuisine(node, 0));
        m.put("cuisine2",   nthCuisine(node, 1));
        return m;
    }

    // gets the text content of a direct child element by name
    private String childText(XdmNode node, String name) {
        for (XdmNode child : node.children()) {
            if (child.getNodeName() != null && name.equals(child.getNodeName().getLocalName())) {
                return child.getStringValue();
            }
        }
        return "";
    }

    // gets the nth cuisine type from the cuisineTypes element
    private String nthCuisine(XdmNode node, int index) {
        int count = 0;
        for (XdmNode child : node.children()) {
            if (child.getNodeName() != null
                    && "cuisineTypes".equals(child.getNodeName().getLocalName())) {
                for (XdmNode ct : child.children()) {
                    if (ct.getNodeName() != null
                            && "cuisineType".equals(ct.getNodeName().getLocalName())) {
                        if (count == index) return ct.getStringValue();
                        count++;
                    }
                }
            }
        }
        return "";
    }
}
