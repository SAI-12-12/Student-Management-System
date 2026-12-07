
package pp;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewMyDetailsServlet")
public class ViewMyDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Check whether the user is logged in
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("email") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        // Step 2: Get the logged-in user's role
        String role = (String) session.getAttribute("role");

        // Step 3: If admin, display admin details
        if ("admin".equalsIgnoreCase(role)) {

            request.getRequestDispatcher("/mydetails.jsp")
                   .forward(request, response);

            return;
        }

        // Step 4: Get the student ID
        Object idValue = session.getAttribute("id");

        if (!(idValue instanceof Integer)) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Student ID is missing. Please log in again."
            );

            return;
        }

        int id = (Integer) idValue;

        // Step 5: Retrieve student details from the database
        try {

            DbConnection db = new DbConnection();

            Student student = db.getStudentById(id);

            // Step 6: Check whether the student exists
            if (student == null) {

                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student details not found."
                );

                return;
            }

            // Step 7: Send student details to the JSP
            request.setAttribute("student", student);

            // Step 8: Display the My Details page
            request.getRequestDispatcher("/mydetails.jsp")
                   .forward(request, response);

        } catch (ClassNotFoundException | SQLException e) {

            throw new ServletException(
                "Unable to retrieve student details.", e
            );
        }
    }
}
