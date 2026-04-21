package com.recipes.servlet;

import com.recipes.util.XMLUtil;
import org.w3c.dom.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

// reads all users from users.xml and passes them to the jsp to display
@WebServlet("/users")
public class UsersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String dataDir = getServletContext().getRealPath("/WEB-INF/data");
        File usersFile = new File(dataDir, "users.xml");

        List<Map<String, String>> users = new ArrayList<>();
        try {
            Document doc = XMLUtil.parseXML(usersFile);
            NodeList userNodes = doc.getElementsByTagName("user");
            for (int i = 0; i < userNodes.getLength(); i++) {
                Element u = (Element) userNodes.item(i);
                Map<String, String> map = new LinkedHashMap<>();
                map.put("id",      u.getAttribute("id"));
                map.put("name",    u.getElementsByTagName("name").item(0).getTextContent());
                map.put("surname", u.getElementsByTagName("surname").item(0).getTextContent());
                map.put("skill",   u.getElementsByTagName("cookingSkillLevel").item(0).getTextContent());
                map.put("cuisine", u.getElementsByTagName("preferredCuisineType").item(0).getTextContent());
                users.add(map);
            }
        } catch (Exception e) {
            req.setAttribute("error", "Could not load users: " + e.getMessage());
        }

        req.setAttribute("users", users);
        req.getRequestDispatcher("/WEB-INF/jsp/users.jsp").forward(req, resp);
    }
}
