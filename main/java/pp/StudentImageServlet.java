
package pp;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/StudentImageServlet")
public class StudentImageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Check login session
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("email") == null) {
            response.sendError(
                HttpServletResponse.SC_UNAUTHORIZED,
                "Please log in to view student images."
            );
            return;
        }

        try {
            // Get student ID from the URL
            int id = Integer.parseInt(request.getParameter("id"));

            DbConnection db = new DbConnection();
            Student s = db.getStudentById(id);

            if (s == null || s.getImage() == null
                    || s.getImage().length == 0) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student image not found."
                );
                return;
            }

            // Get the image type stored in the database
            String imageType = s.getImageType();

            if (imageType == null ||
                    !(imageType.equals("image/jpeg")
                    || imageType.equals("image/png")
                    || imageType.equals("image/webp"))) {
                response.sendError(
                    HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE,
                    "Unsupported image type."
                );
                return;
            }

            // Send image bytes to the browser
            response.setContentType(imageType);
            response.setContentLength(s.getImage().length);
            response.setHeader("Cache-Control", "private, no-store");

            response.getOutputStream().write(s.getImage());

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
