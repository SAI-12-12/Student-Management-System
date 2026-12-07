
package pp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/ViewStudentServlet")
public class ViewStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public ViewStudentServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("email") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String email = (String) session.getAttribute("email");

        try {
            DbConnection db = new DbConnection();

            Connection conn = db.getConnection();

            String query = "select * from studentsdata where email = ?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Student s = new Student();

                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setCourse(rs.getString("course"));
                s.setPhone(rs.getString("phone"));
                s.setAddress(rs.getString("address"));
                s.setImage(rs.getBytes("image"));
                s.setImageType(rs.getString("image_type"));
                s.setImageName(rs.getString("image_name"));

                request.setAttribute("student", s);

                request.getRequestDispatcher("viewstudent.jsp")
                       .forward(request, response);

            } else {

                response.getWriter().println(
                    "<h3>Student details not found.</h3>");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (ClassNotFoundException | SQLException e) {

            throw new ServletException(e);
        }
    }
}
