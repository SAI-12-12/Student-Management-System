
package pp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;

@WebServlet("/RegisterServlet")
@MultipartConfig
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public RegisterServlet() {
        super();
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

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

            if (imagePart.getSize() > 5 * 1024 * 1024) {
                response.getWriter().println(
                    "<h3>Image size must be 5 MB or less.</h3>");
                return;
            }

            imageType = imagePart.getContentType();

            if (imageType == null ||
                    !(imageType.equals("image/jpeg")
                    || imageType.equals("image/png")
                    || imageType.equals("image/webp"))) {

                response.getWriter().println(
                    "<h3>Please upload a JPG, PNG, or WEBP image.</h3>");
                return;
            }

            imageName = imagePart.getSubmittedFileName();

            try (InputStream input = imagePart.getInputStream()) {
                image = input.readAllBytes();
            }
        }

        Student s = new Student();

        s.setName(name);
        s.setEmail(email);
        s.setPassword(password);
        s.setCourse(course);
        s.setPhone(phone);
        s.setAddress(address);
        s.setImage(image);
        s.setImageType(imageType);
        s.setImageName(imageName);

        try {

            DbConnection db = new DbConnection();

            int result = db.insertStudent(s);

            if (result > 0) {

                response.getWriter().println(
                    "<h2>Registration successful!</h2>");
                response.getWriter().println(
                    "<a href='login.html'>Login here</a>");

            } else {

                response.getWriter().println(
                    "<h3>Registration failed. Please try again.</h3>");
            }

        } catch (ClassNotFoundException | SQLException e) {

            throw new ServletException(e);
        }
    }
}
