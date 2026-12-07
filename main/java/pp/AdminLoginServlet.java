
package pp;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Sample admin credentials
        String adminEmail = "admin@gmail.com";
        String adminPassword = "789456123";

        if (email != null && password != null
                && email.equals(adminEmail)
                && password.equals(adminPassword)) {

            // Remove any previous session
            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            // Create a new session for the admin
            HttpSession session = request.getSession(true);

            session.setAttribute("name", "Admin");
            session.setAttribute("email", email);
            session.setAttribute("role", "admin");

            // Redirect to the dashboard
            response.sendRedirect(
                request.getContextPath() + "/loginsuccess.jsp"
            );

        } else {
            response.sendRedirect(
                request.getContextPath() + "/login.html?error=invalid"
            );
        }
    }
}