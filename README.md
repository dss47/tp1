# TP1 — Servlets (Java EE, Tomcat 9)

Student project for the JEE (Servlets) coursework: a Maven WAR web application (`javax.servlet`, Servlet 4.0) built following the course slides, with servlet declarations and mappings in `web.xml`.

## Exercises

- **Exercice 1 — Authentication:** `AuthentificationServlet` displays a form (nom / prenom, POST) and `AccueilServlet` reads the parameters with `getParameter(...)` and displays the welcome message.
- **Exercice 2 — Servlet collaboration:** `ServletPrincipale` calls `ServletSecondaire` between its two messages using `RequestDispatcher` (`include`, and `forward` tested for comparison). A counter is incremented before each message, passed to the second servlet with `request.setAttribute("compteur", ...)` and read back with `getAttribute(...)`, producing the numbered messages 1, 2, 3.
- **Exercice 3 — Session tracking:** `ServletSession` uses `HttpSession` to count, per client, how many times the page has been visited (`getSession()`, `getAttribute`/`setAttribute("count")`).

## Structure

```
src/main/java/tp1/servlets/   AuthentificationServlet, AccueilServlet,
                              ServletPrincipale, ServletSecondaire, ServletSession
src/main/webapp/WEB-INF/web.xml   servlet declarations and URL mappings
pom.xml                         Maven WAR build (javax.servlet-api 4.0.1, provided)
```

## Build and run

Requires Java 17, Maven, and Tomcat 9 (Servlet 4.0 / `javax` — not Tomcat 10+).

```bash
mvn clean package
cp target/tp1.war /var/lib/tomcat9/webapps/
sudo systemctl restart tomcat9
```

Then open:

- `http://localhost:8080/tp1/authentification` — Exo 1 form
- `http://localhost:8080/tp1/servlet-principale` — Exo 2 (numbered messages)
- `http://localhost:8080/tp1/session` — Exo 3 (reload to increment the visit counter)
