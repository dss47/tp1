package tp1.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ServletSecondaire extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
		Integer compteur = (Integer) request.getAttribute("compteur");
        out.println("Message n°" + compteur + ": Je suis dans la servlet secondaire <p>");
        out.println("</body></html>");
    }
}
