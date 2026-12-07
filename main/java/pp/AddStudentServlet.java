
package pp;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/AddStudentServlet")
@MultipartConfig(
    maxFileSize = 5 * 1024 * 1024,
    maxRequestSize = 6 * 1024 * 1024
)
public class AddStudentServlet extends HttpServlet {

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
                "Only admins can add students."
            );
            return;
        }

        request.getRequestDispatcher("addstudent.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("email") == null) {
            response.sendRedirect("login.html");
            return;
        }

        if (!"admin".equals(session.getAttribute("role"))) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only admins can add students."
            );
            return;
        }

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String course = request.getParameter("course");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        Part imagePart = request.getPart("image");

        byte[] image = null;
        String imageType = null;
        String imageName = null;

        if (imagePart != null && imagePart.getSize() > 0) {

            if (imagePart.getSize() > 5L * 1024 * 1024) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Image must be 5 MB or smaller."
                );
                return;
            }

            imageType = imagePart.getContentType();

            if (imageType == null ||
                !(imageType.equals("image/jpeg") ||
                  imageType.equals("image/png") ||
                  imageType.equals("image/webp"))) {

                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Upload a JPG, PNG, or WEBP image."
                );
                return;
            }

            imageName = imagePart.getSubmittedFileName();

            try (InputStream input = imagePart.getInputStream()) {
                image = input.readAllBytes();
            }
        }

        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setPassword(password);
        student.setCourse(course);
        student.setPhone(phone);
        student.setAddress(address);
        student.setImage(image);
        student.setImageType(imageType);
        student.setImageName(imageName);

        try {
            DbConnection db = new DbConnection();
            int result = db.insertStudent(student);

            if (result > 0) {
                response.sendRedirect("AddStudentServlet?success=1");
            } else {
                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to add student."
                );
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(
                "Error while saving student details.", e
            );
        }
    }
}
