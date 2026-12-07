
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="pp.Student" %>
<%@ page import="jakarta.servlet.http.HttpServletResponse" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View All Students</title>

<style>
    * {
        box-sizing: border-box;
    }

    body {
        margin: 0;
        padding: 25px;
        font-family: Arial, sans-serif;
        background-color: #eef2f7;
        color: #333;
    }

    .container {
        max-width: 1200px;
        margin: 20px auto;
        padding: 25px;
        background-color: white;
        border-radius: 10px;
        box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
    }

    h1 {
        text-align: center;
        color: #17365d;
        margin-bottom: 25px;
    }

    .message {
        padding: 12px;
        margin-bottom: 15px;
        border-radius: 5px;
        text-align: center;
        background-color: #d4edda;
        color: #155724;
    }

    .table-wrapper {
        width: 100%;
        overflow-x: auto;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 15px;
    }

    th, td {
        border: 1px solid #ddd;
        padding: 12px;
        text-align: center;
        vertical-align: middle;
    }

    th {
        background-color: #17365d;
        color: white;
    }

    tr:nth-child(even) {
        background-color: #f5f7fa;
    }

    tr:hover {
        background-color: #e8f0fe;
    }

    .student-image {
        width: 65px;
        height: 65px;
        object-fit: cover;
        border-radius: 50%;
        border: 2px solid #ddd;
    }

    .no-image {
        color: #777;
        font-size: 13px;
    }

    .action-link {
        display: inline-block;
        padding: 7px 12px;
        margin: 3px;
        border-radius: 4px;
        text-decoration: none;
        color: white;
        font-size: 13px;
    }

    .edit {
        background-color: #087f8c;
    }

    .edit:hover {
        background-color: #06636d;
    }

    .delete {
        background-color: #dc3545;
        border: none;
        padding: 8px 12px;
        margin: 3px;
        border-radius: 4px;
        color: white;
        cursor: pointer;
        font-size: 13px;
    }

    .delete:hover {
        background-color: #b02a37;
    }

    .back-button {
        display: inline-block;
        margin-top: 22px;
        padding: 11px 18px;
        background-color: #17365d;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }

    .back-button:hover {
        background-color: #0d2440;
    }

    .empty-message {
        text-align: center;
        padding: 20px;
        color: #777;
    }
</style>
</head>

<body>

<%
    // Check whether the user is logged in
    if (session.getAttribute("email") == null) {
        response.sendRedirect("login.html");
        return;
    }

    // Only admin can view all students
    String role = (String) session.getAttribute("role");

    if (!"admin".equalsIgnoreCase(role)) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        request.setAttribute("message",
                "Access denied. Only administrators can view all students.");
        request.getRequestDispatcher("accessdenied.jsp")
               .forward(request, response);
        return;
    }

    // Get student records from the servlet
    List<Student> studentList =
            (List<Student>) request.getAttribute("studentList");
%>

<div class="container">

    <h1>All Students Details</h1>

    <% if ("1".equals(request.getParameter("updated"))) { %>
        <div class="message">Student details updated successfully!</div>
    <% } %>

    <% if ("1".equals(request.getParameter("deleted"))) { %>
        <div class="message">Student deleted successfully!</div>
    <% } %>

    <div class="table-wrapper">

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Image</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Course</th>
                    <th>Phone</th>
                    <th>Address</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>

            <% if (studentList != null && !studentList.isEmpty()) { %>

                <% for (Student s : studentList) { %>

                    <tr>
                        <td><%= s.getId() %></td>

                        <td>
                            <% if (s.getImage() != null
                                    && s.getImage().length > 0) { %>

                                <img
                                    class="student-image"
                                    src="StudentImageServlet?id=<%= s.getId() %>"
                                    alt="Student Image">

                            <% } else { %>

                                <span class="no-image">No Image</span>

                            <% } %>
                        </td>

                        <td><%= s.getName() %></td>
                        <td><%= s.getEmail() %></td>
                        <td><%= s.getCourse() %></td>
                        <td><%= s.getPhone() %></td>
                        <td><%= s.getAddress() %></td>

                        <td>
                            <a class="action-link edit"
                               href="EditStudentServlet?id=<%= s.getId() %>">
                                Edit
                            </a>

                            <form action="DeleteStudentServlet"
                                  method="post"
                                  style="display:inline;"
                                  onsubmit="return confirm('Are you sure you want to delete this student?');">

                                <input type="hidden"
                                       name="id"
                                       value="<%= s.getId() %>">

                                <button type="submit" class="delete">
                                    Delete
                                </button>
                            </form>
                        </td>
                    </tr>

                <% } %>

            <% } else { %>

                <tr>
                    <td colspan="8" class="empty-message">
                        No student records found.
                    </td>
                </tr>

            <% } %>

            </tbody>
        </table>

    </div>

    <a href="loginsuccess.jsp" class="back-button">
        Back to Dashboard
    </a>

</div>

</body>
</html>
