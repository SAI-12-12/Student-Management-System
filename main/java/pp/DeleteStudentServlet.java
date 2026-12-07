
package pp;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("email") == null) {
            response.sendRedirect("login.html");
            return;
        }

        if (!"admin".equals(session.getAttribute("role"))) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only admins can delete student records."
            );
            return;
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            DbConnection db = new DbConnection();
            int result = db.deleteStudent(id);

            if (result > 0) {
                response.sendRedirect(
                    "ViewAllStudentsServlet?deleted=1"
                );
            } else {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student not found."
                );
            }

        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid student ID."
            );
        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(e);
        }
    }
}
