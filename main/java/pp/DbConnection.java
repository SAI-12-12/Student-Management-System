
package pp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DbConnection {

    String url;
    String username;
    String password;
    Connection conn;

    public DbConnection() throws ClassNotFoundException {
        url = "jdbc:mysql://localhost:3306/studentdb";
        username = "root";
        password = "root";

        Class.forName("com.mysql.cj.jdbc.Driver");
    }

    public Connection getConnection() throws SQLException {
        conn = DriverManager.getConnection(url, username, password);
        return conn;
    }

    // Register student. New accounts receive role = student
    // from the database default.
    public int insertStudent(Student s) throws SQLException {
        String insert = "INSERT INTO studentsdata "
                + "(name, email, password, course, phone, address, "
                + "image, image_type, image_name) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(insert)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPassword());
            ps.setString(4, s.getCourse());
            ps.setString(5, s.getPhone());
            ps.setString(6, s.getAddress());
            ps.setBytes(7, s.getImage());
            ps.setString(8, s.getImageType());
            ps.setString(9, s.getImageName());

            return ps.executeUpdate();
        }
    }

    // Retrieve the logged-in user's details and role.
    public Student getStudentForLogin(Student input)
            throws SQLException {

        String query = "SELECT id, name, email, password, role "
                + "FROM studentsdata WHERE email = ? AND password = ?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(query)) {

            ps.setString(1, input.getEmail());
            ps.setString(2, input.getPassword());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student();

                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setEmail(rs.getString("email"));
                    s.setPassword(rs.getString("password"));
                    s.setRole(rs.getString("role"));

                    return s;
                }
            }
        }

        return null;
    }

    // Keep this method if another part of your project uses it.
    public boolean validStudent(Student s) throws SQLException {
        return getStudentForLogin(s) != null;
    }

    // View all students
    public List<Student> viewStudents() throws SQLException {
        List<Student> studentList = new ArrayList<>();

        String query = "SELECT * FROM studentsdata";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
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

                studentList.add(s);
            }
        }

        return studentList;
    }

    // Retrieve one student using ID
    public Student getStudentById(int id) throws SQLException {
        String query = "SELECT * FROM studentsdata WHERE id = ?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student();

                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setEmail(rs.getString("email"));
                    s.setPassword(rs.getString("password"));
                    s.setCourse(rs.getString("course"));
                    s.setPhone(rs.getString("phone"));
                    s.setAddress(rs.getString("address"));
                    s.setImage(rs.getBytes("image"));
                    s.setImageType(rs.getString("image_type"));
                    s.setImageName(rs.getString("image_name"));
                    s.setRole(rs.getString("role"));

                    return s;
                }
            }
        }

        return null;
    }

    // Update student details
    public int updateStudent(Student s) throws SQLException {
        String update = "UPDATE studentsdata SET name = ?, email = ?, "
                + "course = ?, phone = ?, address = ? WHERE id = ?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(update)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getPhone());
            ps.setString(5, s.getAddress());
            ps.setInt(6, s.getId());

            return ps.executeUpdate();
        }
    }

    // Delete student
    public int deleteStudent(int id) throws SQLException {
        String delete = "DELETE FROM studentsdata WHERE id = ?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(delete)) {

            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
}
