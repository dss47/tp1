package tp1.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AuthentificationServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<form action=\"accueil\" method=\"post\">");
        out.println("Nom: <input name=\"nom\"><p>");
        out.println("Prénom: <input name=\"prenom\"><p>");
        out.println("<input type=\"submit\" value=\"Envoyer\">");
        out.println("<input type=\"reset\" value=\"Annuler\">");
        out.println("</form>");
        out.println("</body></html>");
    }
}
