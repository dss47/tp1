package tp1.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ServletPrincipale extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		int compteur = 0;
		out.println("<html><body>");
		compteur++;
		out.println("Message n°" + compteur +": Je suis dans la servlet principale <p>");
		compteur++;
		RequestDispatcher disp = this.getServletContext().getRequestDispatcher("/servlet-secondaire");
		request.setAttribute("compteur", compteur);
		disp.include(request, response);
		// Remarque: disp.forward(request, response); Ecrase ce qui est avant et le code d'après n'est pas executé
		compteur++;
		out.println("Message n°" + compteur +": De retour dans la servlet principale <p>");
		out.println("</body></html>");
	}
}
