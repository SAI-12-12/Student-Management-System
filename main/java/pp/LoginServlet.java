
package pp;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Student input = new Student();
        input.setEmail(email);
        input.setPassword(password);

        try {
            DbConnection db = new DbConnection();
            Student user = db.getStudentForLogin(input);

            if (user != null) {

                HttpSession oldSession = request.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                HttpSession session = request.getSession(true);

                session.setAttribute("id", user.getId());
                session.setAttribute("name", user.getName());
                session.setAttribute("email", user.getEmail());
                session.setAttribute("role", user.getRole());

                response.sendRedirect(
                    request.getContextPath() + "/loginsuccess.jsp"
                );

            } else {
                response.sendRedirect(
                    request.getContextPath() + "/login.html?error=invalid"
                );
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(
                "Unable to validate login.", e
            );
        }
    }
}
