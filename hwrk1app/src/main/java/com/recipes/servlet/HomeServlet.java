package com.recipes.servlet;

import com.recipes.util.XMLUtil;
import org.w3c.dom.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String dataDir = getServletContext().getRealPath("/WEB-INF/data");
        File usersFile = new File(dataDir, "users.xml");

        // default values in case something goes wrong reading the file
        String name = "Guest", surname = "", skill = "N/A", cuisine = "N/A";
        try {
            Document doc = XMLUtil.parseXML(usersFile);
            NodeList users = doc.getElementsByTagName("user");
            // i only want the first user in the xml file
            if (users.getLength() > 0) {
                Element u = (Element) users.item(0);
                name    = u.getElementsByTagName("name").item(0).getTextContent();
                surname = u.getElementsByTagName("surname").item(0).getTextContent();
                skill   = u.getElementsByTagName("cookingSkillLevel").item(0).getTextContent();
                cuisine = u.getElementsByTagName("preferredCuisineType").item(0).getTextContent();
            }
        } catch (Exception e) {
            req.setAttribute("error", "Could not load user: " + e.getMessage());
        }

        // pass the user data to the jsp so it can display it on the home page
        req.setAttribute("userName",    name);
        req.setAttribute("userSurname", surname);
        req.setAttribute("userSkill",   skill);
        req.setAttribute("userCuisine", cuisine);
        req.getRequestDispatcher("/WEB-INF/jsp/home.jsp").forward(req, resp);
    }
}
