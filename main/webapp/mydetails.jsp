
<%@ page import="pp.Student" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String name = (String) session.getAttribute("name");
    String email = (String) session.getAttribute("email");
    String role = (String) session.getAttribute("role");

    boolean isAdmin = "admin".equalsIgnoreCase(role);

    Student student = (Student) request.getAttribute("student");

    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Details</title>

    <style>
        body {
            margin: 0;
            padding: 30px;
            font-family: Arial, sans-serif;
            background-color: #f0f4f8;
        }

        .container {
            max-width: 600px;
            margin: 30px auto;
            padding: 30px;
            background-color: white;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #17365d;
            margin-bottom: 25px;
        }

        .details {
            margin-bottom: 15px;
            padding: 12px;
            background-color: #f5f7fa;
            border-radius: 6px;
        }

        .details strong {
            display: inline-block;
            width: 120px;
            color: #333;
        }

        .profile-image {
            display: block;
            width: 120px;
            height: 120px;
            margin: 0 auto 20px;
            border-radius: 50%;
            object-fit: cover;
            border: 3px solid #17365d;
        }

        .buttons {
            display: flex;
            justify-content: center;
            gap: 12px;
            margin-top: 25px;
            flex-wrap: wrap;
        }

        .button {
            display: inline-block;
            padding: 11px 20px;
            color: white;
            background-color: #17365d;
            text-decoration: none;
            border-radius: 6px;
        }

        .edit {
            background-color: #198754;
        }

        .button:hover {
            opacity: 0.85;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>My Details</h2>

    <% if (isAdmin) { %>

        <div class="details">
            <strong>Name:</strong>
            <%= name == null ? "" : name %>
        </div>

        <div class="details">
            <strong>Email:</strong>
            <%= email == null ? "" : email %>
        </div>

        <div class="details">
            <strong>Role:</strong>
            Admin
        </div>

    <% } else if (student != null) { %>

        <% if (student.getImage() != null) { %>
            <img
                class="profile-image"
                src="<%= contextPath %>/StudentImageServlet?id=<%= student.getId() %>"
                alt="Student Profile">
        <% } %>

        <div class="details">
            <strong>Student ID:</strong>
            <%= student.getId() %>
        </div>

        <div class="details">
            <strong>Name:</strong>
            <%= student.getName() == null ? "" : student.getName() %>
        </div>

        <div class="details">
            <strong>Email:</strong>
            <%= student.getEmail() == null ? "" : student.getEmail() %>
        </div>

        <div class="details">
            <strong>Course:</strong>
            <%= student.getCourse() == null ? "" : student.getCourse() %>
        </div>

        <div class="details">
            <strong>Phone:</strong>
            <%= student.getPhone() == null ? "" : student.getPhone() %>
        </div>

        <div class="details">
            <strong>Address:</strong>
            <%= student.getAddress() == null ? "" : student.getAddress() %>
        </div>

    <% } else { %>

        <p>Details are unavailable. Please open this page from your dashboard.</p>

    <% } %>

    <div class="buttons">

        <a class="button"
           href="<%= contextPath %>/loginsuccess.jsp">
            Back to Dashboard
        </a>

        <% if (!isAdmin && student != null) { %>

            <a class="button edit"
               href="<%= contextPath %>/EditStudentServlet?id=<%= student.getId() %>">
                Edit My Details
            </a>

        <% } %>

    </div>

</div>

</body>
</html>
