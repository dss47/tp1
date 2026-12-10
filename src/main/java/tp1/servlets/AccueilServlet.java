package tp1.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AccueilServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        out.println("<html><body>");
        out.println("Bienvenue " + prenom + " " + nom);
        out.println("</body></html>");
    }
}
