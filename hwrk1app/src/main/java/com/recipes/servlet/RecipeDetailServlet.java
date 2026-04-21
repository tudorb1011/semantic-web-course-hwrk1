package com.recipes.servlet;

import com.recipes.util.XQueryUtil;
import net.sf.saxon.s9api.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.util.Collections;

// i use xpath here to find a specific recipe by its id attribute
// the id comes from the url parameter, for example /recipe?id=1
@WebServlet("/recipe")
public class RecipeDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id = req.getParameter("id");

        // if no id was given just redirect back to the list
        if (id == null || id.isBlank()) {
            resp.sendRedirect(req.getContextPath() + "/recipes");
            return;
        }

        String dataDir = getServletContext().getRealPath("/WEB-INF/data");
        File recipesFile = new File(dataDir, "recipes.xml");

        try {
            XdmNode doc = XQueryUtil.buildDocument(recipesFile);

            // xpath expression to find the recipe with the matching id
            XdmValue result = XQueryUtil.evaluateXPath(
                    doc,
                    "/recipes/recipe[@id = $rid]",
                    Collections.singletonMap("rid", id)
            );

            if (result.size() == 0) {
                req.setAttribute("error", "Recipe with id '" + id + "' not found.");
                req.getRequestDispatcher("/WEB-INF/jsp/recipe-detail.jsp").forward(req, resp);
                return;
            }

            // i take the first result and extract the individual fields from it
            XdmNode recipe = (XdmNode) result.itemAt(0);

            String title      = getText(recipe, "title");
            String difficulty = getText(recipe, "difficultyLevel");
            String cuisine1   = getTextAt(recipe, "cuisineTypes/cuisineType", 0);
            String cuisine2   = getTextAt(recipe, "cuisineTypes/cuisineType", 1);

            req.setAttribute("recipeId",   id);
            req.setAttribute("title",      title);
            req.setAttribute("difficulty", difficulty);
            req.setAttribute("cuisine1",   cuisine1);
            req.setAttribute("cuisine2",   cuisine2);
            req.getRequestDispatcher("/WEB-INF/jsp/recipe-detail.jsp").forward(req, resp);

        } catch (SaxonApiException e) {
            throw new ServletException("XPath evaluation failed: " + e.getMessage(), e);
        }
    }

    // helper to get the text content of a child element by name
    private String getText(XdmNode parent, String childName) throws SaxonApiException {
        XdmValue v = XQueryUtil.evaluateXPath(parent, childName, Collections.emptyMap());
        return v.size() > 0 ? v.itemAt(0).getStringValue() : "";
    }

    // same but i can pick a specific index, useful for getting cuisine1 and cuisine2
    private String getTextAt(XdmNode parent, String path, int index) throws SaxonApiException {
        XdmValue v = XQueryUtil.evaluateXPath(parent, path, Collections.emptyMap());
        return v.size() > index ? v.itemAt(index).getStringValue() : "";
    }
}
