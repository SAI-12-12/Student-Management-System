
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    String email = (String) session.getAttribute("email");
    String name = (String) session.getAttribute("name");
    String role = (String) session.getAttribute("role");

    if (email == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    if (name == null || name.trim().isEmpty()) {
        name = "User";
    }

    String contextPath = request.getContextPath();
    boolean isAdmin = "admin".equalsIgnoreCase(role);
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Management Dashboard</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #eef2f7;
            color: #333;
        }

        .header {
            background: #17365d;
            color: white;
            padding: 25px;
            text-align: center;
        }

        .header h1 {
            margin: 0 0 10px;
        }

        .container {
            max-width: 1100px;
            margin: 35px auto;
            padding: 20px;
        }

        .welcome {
            text-align: center;
            margin-bottom: 30px;
        }

        .welcome h2 {
            color: #17365d;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 22px;
        }

        .card {
            background: white;
            padding: 25px 20px;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
            transition: transform 0.2s;
        }

        .card:hover {
            transform: translateY(-5px);
        }

        .card h3 {
            color: #17365d;
            margin-bottom: 12px;
        }

        .card p {
            color: #666;
            min-height: 40px;
            line-height: 1.5;
        }

        .button {
            display: inline-block;
            margin-top: 12px;
            padding: 11px 18px;
            background: #087f8c;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .button:hover {
            background: #06636d;
        }

        .logout {
            background: #dc3545;
        }

        .logout:hover {
            background: #b02a37;
        }

        .footer {
            text-align: center;
            padding: 20px;
            margin-top: 25px;
            color: #666;
        }
    </style>
</head>

<body>

    <div class="header">
        <h1>Student Management System</h1>
        <p>Welcome to your dashboard</p>
    </div>

    <div class="container">

        <div class="welcome">
            <h2>Login Successful!</h2>
            <h3>Welcome, <%= name %></h3>
            <p>
                Role:
                <strong><%= role == null ? "User" : role %></strong>
            </p>
        </div>

        <div class="cards">

            <!-- 1. My Details: visible to admin and students -->
            <div class="card">
                <h3>My Details</h3>
                <p>View your name, email and personal information.</p>

                <a class="button"
                   href="<%= contextPath %>/ViewMyDetailsServlet">
                    View My Details
                </a>
            </div>

            <% if (isAdmin) { %>

            <!-- 2. View All Students: admin only -->
            <div class="card">
                <h3>View All Students</h3>
                <p>View all registered student records.</p>

                <a class="button"
                   href="<%= contextPath %>/ViewAllStudentsServlet">
                    View All Students
                </a>
            </div>

            <!-- 3. Add Student: admin only -->
            <div class="card">
                <h3>Add Student</h3>
                <p>Register a new student in the system.</p>

                <a class="button"
                   href="<%= contextPath %>/AddStudentServlet">
                    Add Student
                </a>
            </div>

            <% } %>

            <!-- 4. Logout: visible to everyone -->
            <div class="card">
                <h3>Logout</h3>
                <p>Securely log out of your account.</p>

                <a class="button logout"
                   href="<%= contextPath %>/LogoutServlet">
                    Logout
                </a>
            </div>

        </div>
    </div>

    <div class="footer">
        <p>Student Management System &copy; 2026</p>
    </div>

</body>
</html>