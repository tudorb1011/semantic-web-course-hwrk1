package com.recipes.servlet;

import com.recipes.util.XMLUtil;
import org.w3c.dom.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.util.Arrays;
import java.util.List;

// handles the add recipe form, validates the input and saves the new recipe to recipes.xml
@WebServlet("/add-recipe")
public class AddRecipeServlet extends HttpServlet {

    // these are the only valid values, i ll check against them during validation
    private static final List<String> VALID_CUISINES = Arrays.asList(
            "Italian", "European", "Asian", "Mexican", "French", "American",
            "Mediterranean", "Indian", "Japanese", "Chinese", "Greek",
            "Spanish", "Thai", "Middle Eastern", "British"
    );
    private static final List<String> VALID_LEVELS = Arrays.asList(
            "Beginner", "Intermediate", "Advanced"
    );

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // just show the empty form with the dropdown options
        req.setAttribute("cuisines", VALID_CUISINES);
        req.setAttribute("levels",   VALID_LEVELS);
        req.getRequestDispatcher("/WEB-INF/jsp/add-recipe.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String title      = req.getParameter("title");
        String cuisine1   = req.getParameter("cuisine1");
        String cuisine2   = req.getParameter("cuisine2");
        String difficulty = req.getParameter("difficultyLevel");

        String error = validate(title, cuisine1, cuisine2, difficulty);
        if (error != null) {
            // if validation fails i send the error back and keep the form filled in
            req.setAttribute("error",      error);
            req.setAttribute("cuisines",   VALID_CUISINES);
            req.setAttribute("levels",     VALID_LEVELS);
            req.setAttribute("title",      title);
            req.setAttribute("cuisine1",   cuisine1);
            req.setAttribute("cuisine2",   cuisine2);
            req.setAttribute("difficulty", difficulty);
            req.getRequestDispatcher("/WEB-INF/jsp/add-recipe.jsp").forward(req, resp);
            return;
        }

        String dataDir = getServletContext().getRealPath("/WEB-INF/data");
        File recipesFile = new File(dataDir, "recipes.xml");
        try {
            // load the existing xml, build a new recipe element and append it
            Document doc = XMLUtil.parseXML(recipesFile);
            int newId = XMLUtil.nextId(doc, "recipe");

            Element recipe = doc.createElement("recipe");
            recipe.setAttribute("id", String.valueOf(newId));

            appendText(doc, recipe, "title", title.trim());

            Element cuisineTypes = doc.createElement("cuisineTypes");
            appendText(doc, cuisineTypes, "cuisineType", cuisine1);
            appendText(doc, cuisineTypes, "cuisineType", cuisine2);
            recipe.appendChild(cuisineTypes);

            appendText(doc, recipe, "difficultyLevel", difficulty);

            doc.getDocumentElement().appendChild(recipe);
            XMLUtil.writeXML(doc, recipesFile);

            req.setAttribute("success", "Recipe \"" + title.trim() + "\" added successfully!");
        } catch (Exception e) {
            req.setAttribute("error", "Failed to save recipe: " + e.getMessage());
        }

        req.setAttribute("cuisines", VALID_CUISINES);
        req.setAttribute("levels",   VALID_LEVELS);
        req.getRequestDispatcher("/WEB-INF/jsp/add-recipe.jsp").forward(req, resp);
    }

    // i check that title is not empty, both cuisines are valid and different, and level is valid
    private String validate(String title, String c1, String c2, String level) {
        if (title == null || title.isBlank())              return "Title is required.";
        if (c1 == null || !VALID_CUISINES.contains(c1))    return "Please select a valid first cuisine type.";
        if (c2 == null || !VALID_CUISINES.contains(c2))    return "Please select a valid second cuisine type.";
        if (c1.equals(c2))                                 return "The two cuisine types must be different.";
        if (level == null || !VALID_LEVELS.contains(level)) return "Please select a valid difficulty level.";
        return null;
    }

    // small helper to create a text element and attach it to a parent
    private void appendText(Document doc, Element parent, String tag, String text) {
        Element el = doc.createElement(tag);
        el.setTextContent(text);
        parent.appendChild(el);
    }
}
