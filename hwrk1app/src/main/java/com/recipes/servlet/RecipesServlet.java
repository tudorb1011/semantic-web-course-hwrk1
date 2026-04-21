package com.recipes.servlet;

import com.recipes.util.XMLUtil;
import com.recipes.util.XQueryUtil;
import org.w3c.dom.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

// this servlet handles the recipe list page
// i read the xml file into memory, then apply the xsl transformation to get the html
// the xsl colors rows yellow if the difficulty matches the user s skill level, green otherwise
@WebServlet("/recipes")
public class RecipesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String dataDir = getServletContext().getRealPath("/WEB-INF/data");
        String xslDir  = getServletContext().getRealPath("/WEB-INF/xsl");

        File recipesFile = new File(dataDir, "recipes.xml");
        File usersFile   = new File(dataDir, "users.xml");
        File xslFile     = new File(xslDir,  "recipes.xsl");

        // i need the first user s skill level to pass it to the xsl so it knows which rows to color yellow
        String skillLevel = "Beginner";
        String userName   = "User";
        try {
            Document usersDoc = XMLUtil.parseXML(usersFile);
            NodeList users = usersDoc.getElementsByTagName("user");
            if (users.getLength() > 0) {
                Element u = (Element) users.item(0);
                skillLevel = u.getElementsByTagName("cookingSkillLevel").item(0).getTextContent();
                userName   = u.getElementsByTagName("name").item(0).getTextContent()
                           + " " + u.getElementsByTagName("surname").item(0).getTextContent();
            }
        } catch (Exception ignored) {}

        try {
            // i pass these as parameters to the xsl file so it can use them in the transformation
            Map<String, String> params = new HashMap<>();
            params.put("userSkillLevel", skillLevel);
            params.put("userName",       userName);
            params.put("contextPath",    req.getContextPath());

            String html = XQueryUtil.applyXslt(recipesFile, xslFile, params);
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().write(html);
        } catch (Exception e) {
            throw new ServletException("XSLT transformation failed: " + e.getMessage(), e);
        }
    }
}
