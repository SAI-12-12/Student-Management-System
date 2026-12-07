
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="pp.Student" %>

<%
    // Check whether the user is logged in
    if (session == null || session.getAttribute("email") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    // Get student details from the servlet
    Student s = (Student) request.getAttribute("student");

    if (s == null) {
        response.sendError(
            HttpServletResponse.SC_NOT_FOUND,
            "Student details not found. Please open this page from the Edit button."
        );
        return;
    }

    String role = (String) session.getAttribute("role");
    boolean isAdmin = "admin".equalsIgnoreCase(role);
    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Edit Student Details</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background-color: #f0f4f8;
            margin: 0;
            padding: 30px 15px;
        }

        .container {
            width: 450px;
            max-width: 100%;
            margin: 30px auto;
            background-color: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #1e40af;
            margin-bottom: 25px;
        }

        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
            color: #334155;
        }

        input,
        textarea {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-family: Arial, sans-serif;
            font-size: 14px;
        }

        input:focus,
        textarea:focus {
            outline: none;
            border-color: #2563eb;
        }

        textarea {
            resize: vertical;
            min-height: 75px;
        }

        button {
            width: 100%;
            margin-top: 22px;
            padding: 12px;
            background-color: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
        }

        button:hover {
            background-color: #1d4ed8;
        }

        .back {
            display: block;
            text-align: center;
            margin-top: 18px;
            text-decoration: none;
            color: #2563eb;
        }

        .back:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Edit Student Details</h2>

    <form action="<%= contextPath %>/EditStudentServlet" method="post">

        <!-- Student ID is sent to the servlet but is not editable -->
        <input type="hidden" name="id"
               value="<%= s.getId() %>">

        <label for="name">Name:</label>
        <input type="text"
               id="name"
               name="name"
               value="<%= s.getName() == null ? "" : s.getName() %>"
               required>

        <label for="email">Email:</label>
        <input type="email"
               id="email"
               name="email"
               value="<%= s.getEmail() == null ? "" : s.getEmail() %>"
               required>

        <label for="course">Course:</label>
        <input type="text"
               id="course"
               name="course"
               value="<%= s.getCourse() == null ? "" : s.getCourse() %>"
               required>

        <label for="phone">Phone:</label>
        <input type="text"
               id="phone"
               name="phone"
               value="<%= s.getPhone() == null ? "" : s.getPhone() %>">

        <label for="address">Address:</label>
        <textarea id="address"
                  name="address"><%= s.getAddress() == null ? "" : s.getAddress() %></textarea>

        <button type="submit">Update Details</button>

    </form>

    <% if (isAdmin) { %>

        <a class="back"
           href="<%= contextPath %>/ViewAllStudentsServlet">
            Back to All Students
        </a>

    <% } else { %>

        <a class="back"
           href="<%= contextPath %>/ViewMyDetailsServlet">
            Back to My Details
        </a>

    <% } %>

</div>

</body>
</html>
