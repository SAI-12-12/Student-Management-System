
package pp;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/EditStudentServlet")
public class EditStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Check whether the logged-in user can edit this student
    private boolean canEdit(HttpSession session, int requestedId) {

        String role = (String) session.getAttribute("role");

        // Admin can edit student records
        if ("admin".equalsIgnoreCase(role)) {
            return true;
        }

        // Students can edit only their own record
        Object sessionId = session.getAttribute("id");

        return sessionId instanceof Integer
                && ((Integer) sessionId).intValue() == requestedId;
    }

    // Display the edit form
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("email") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        // Only admins and students can edit student records
        String role = (String) session.getAttribute("role");

        if (!"admin".equalsIgnoreCase(role)
                && !"student".equalsIgnoreCase(role)) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "You do not have permission to edit student details."
            );
            return;
        }

        String idParameter = request.getParameter("id");

        if (idParameter == null || idParameter.trim().isEmpty()) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Student ID is required."
            );
            return;
        }

        try {
            int id = Integer.parseInt(idParameter);

            if (id <= 0) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid student ID."
                );
                return;
            }

            if (!canEdit(session, id)) {
                response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "You cannot edit another student's details."
                );
                return;
            }

            DbConnection db = new DbConnection();

            Student student = db.getStudentById(id);

            if (student == null) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student not found."
                );
                return;
            }

            request.setAttribute("student", student);

            request.getRequestDispatcher("/editstudent.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid student ID."
            );

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(
                "Unable to retrieve student details.", e
            );
        }
    }

    // Save edited student details
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("email") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        String role = (String) session.getAttribute("role");

        if (!"admin".equalsIgnoreCase(role)
                && !"student".equalsIgnoreCase(role)) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "You do not have permission to edit student details."
            );
            return;
        }

        String idParameter = request.getParameter("id");

        if (idParameter == null || idParameter.trim().isEmpty()) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Student ID is required."
            );
            return;
        }

        try {
            int id = Integer.parseInt(idParameter);

            if (id <= 0) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid student ID."
                );
                return;
            }

            // Check permissions before updating
            if (!canEdit(session, id)) {
                response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "You cannot edit another student's details."
                );
                return;
            }

            // Read values submitted by the edit form
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String course = request.getParameter("course");
            String phone = request.getParameter("phone");
            String address = request.getParameter("address");

            // Basic validation
            if (name == null || name.trim().isEmpty()
                    || email == null || email.trim().isEmpty()) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Name and email are required."
                );
                return;
            }

            // Create Student object
            Student student = new Student();

            student.setId(id);
            student.setName(name.trim());
            student.setEmail(email.trim());
            student.setCourse(course == null ? "" : course.trim());
            student.setPhone(phone == null ? "" : phone.trim());
            student.setAddress(address == null ? "" : address.trim());

            DbConnection db = new DbConnection();

            // Confirm that the student exists
            Student existing = db.getStudentById(id);

            if (existing == null) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student not found."
                );
                return;
            }

            // Update database
            int result = db.updateStudent(student);

            if (result > 0) {

                // Refresh session details when a student edits their own record
                if (!"admin".equalsIgnoreCase(role)) {
                    session.setAttribute("email", student.getEmail());
                    session.setAttribute("name", student.getName());
                }

                // Redirect based on user role
                if ("admin".equalsIgnoreCase(role)) {
                    response.sendRedirect(
                        request.getContextPath()
                        + "/ViewAllStudentsServlet?updated=1"
                    );
                } else {
                    response.sendRedirect(
                        request.getContextPath()
                        + "/ViewMyDetailsServlet?updated=1"
                    );
                }

            } else {
                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "No changes were saved. Please check the database update method."
                );
            }

        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid student ID."
            );

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(
                "Unable to update student details.", e
            );
        }
    }
}
