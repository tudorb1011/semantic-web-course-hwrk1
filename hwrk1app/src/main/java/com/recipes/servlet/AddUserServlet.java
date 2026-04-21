package com.recipes.servlet;

import com.recipes.util.XMLUtil;
import org.w3c.dom.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.util.Arrays;
import java.util.List;

// handles the add user form, saves the user to users.xml and then validates the file against the xsd schema
@WebServlet("/add-user")
public class AddUserServlet extends HttpServlet {

    private static final List<String> VALID_SKILLS = Arrays.asList(
            "Beginner", "Intermediate", "Advanced"
    );
    private static final List<String> VALID_CUISINES = Arrays.asList(
            "Italian", "European", "Asian", "Mexican", "French", "American",
            "Mediterranean", "Indian", "Japanese", "Chinese", "Greek",
            "Spanish", "Thai", "Middle Eastern", "British"
    );

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // just show the empty form with dropdown options
        req.setAttribute("skills",   VALID_SKILLS);
        req.setAttribute("cuisines", VALID_CUISINES);
        req.getRequestDispatcher("/WEB-INF/jsp/add-user.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name    = req.getParameter("name");
        String surname = req.getParameter("surname");
        String skill   = req.getParameter("cookingSkillLevel");
        String cuisine = req.getParameter("preferredCuisineType");

        String error = validate(name, surname, skill, cuisine);
        if (error != null) {
            req.setAttribute("error",    error);
            req.setAttribute("skills",   VALID_SKILLS);
            req.setAttribute("cuisines", VALID_CUISINES);
            req.getRequestDispatcher("/WEB-INF/jsp/add-user.jsp").forward(req, resp);
            return;
        }

        String dataDir = getServletContext().getRealPath("/WEB-INF/data");
        File usersFile = new File(dataDir, "users.xml");
        try {
            // load the existing users xml, add the new user element and save it back
            Document doc = XMLUtil.parseXML(usersFile);
            int newId = XMLUtil.nextId(doc, "user");

            Element user = doc.createElement("user");
            user.setAttribute("id", String.valueOf(newId));
            appendText(doc, user, "name",                 name.trim());
            appendText(doc, user, "surname",              surname.trim());
            appendText(doc, user, "cookingSkillLevel",    skill);
            appendText(doc, user, "preferredCuisineType", cuisine);

            doc.getDocumentElement().appendChild(user);
            XMLUtil.writeXML(doc, usersFile);

            // after saving i validate the file against the xsd to make sure everything is still valid
            String schemaDir = getServletContext().getRealPath("/WEB-INF/schema");
            String xsdError = XMLUtil.validateAgainstXSD(usersFile, new File(schemaDir, "users.xsd"));
            if (xsdError != null) {
                req.setAttribute("warning", "User saved but XSD validation reported: " + xsdError);
            } else {
                req.setAttribute("success", "User \"" + name.trim() + " " + surname.trim() + "\" added successfully!");
            }
        } catch (Exception e) {
            req.setAttribute("error", "Failed to save user: " + e.getMessage());
        }

        req.setAttribute("skills",   VALID_SKILLS);
        req.setAttribute("cuisines", VALID_CUISINES);
        req.getRequestDispatcher("/WEB-INF/jsp/add-user.jsp").forward(req, resp);
    }

    // basic validation, all fields are required and must be from the predefined lists
    private String validate(String name, String surname, String skill, String cuisine) {
        if (name == null || name.isBlank())                      return "Name is required.";
        if (surname == null || surname.isBlank())                 return "Surname is required.";
        if (skill == null || !VALID_SKILLS.contains(skill))       return "Please select a valid cooking skill level.";
        if (cuisine == null || !VALID_CUISINES.contains(cuisine)) return "Please select a valid cuisine type.";
        return null;
    }

    // small helper to create a text element and attach it to a parent
    private void appendText(Document doc, Element parent, String tag, String text) {
        Element el = doc.createElement(tag);
        el.setTextContent(text);
        parent.appendChild(el);
    }
}
