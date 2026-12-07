
package pp;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewAllStudentsServlet")
public class ViewAllStudentsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("email") == null) {
            response.sendRedirect("login.html");
            return;
        }

        if (!"admin".equals(session.getAttribute("role"))) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only admins can view all students."
            );
            return;
        }

        try {
            DbConnection db = new DbConnection();

            List<Student> studentList = db.viewStudents();

            request.setAttribute("studentList", studentList);

            request.getRequestDispatcher("viewallstudents.jsp")
                   .forward(request, response);

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(
                "Unable to retrieve student records.", e
            );
        }
    }
}
