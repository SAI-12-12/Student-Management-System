
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="pp.Student" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Student Details</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #eaf2f8;
        margin: 0;
        padding: 30px;
    }

    .container {
        width: 450px;
        max-width: 90%;
        margin: 40px auto;
        padding: 25px;
        background-color: white;
        border-radius: 10px;
        box-shadow: 0 4px 10px rgba(0, 0, 0, 0.15);
    }

    h2 {
        text-align: center;
        color: #1d3557;
    }

    .details {
        margin-top: 25px;
    }

    .details p {
        padding: 10px;
        border-bottom: 1px solid #ddd;
        color: #333;
    }

    .button {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 18px;
        background-color: #1d3557;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }

    .button:hover {
        background-color: #457b9d;
    }

    .center {
        text-align: center;
    }
</style>
</head>

<body>

<div class="container">

    <h2>My Student Details</h2>

    <%
        Student s = (Student) request.getAttribute("student");

        if (s != null) {
    %>

    <div class="details">
        <p><strong>Student ID:</strong> <%= s.getId() %></p>
        <p><strong>Name:</strong> <%= s.getName() %></p>
        <p><strong>Email:</strong> <%= s.getEmail() %></p>
        <p><strong>Course:</strong> <%= s.getCourse() %></p>
        <p><strong>Phone:</strong> <%= s.getPhone() %></p>
        <p><strong>Address:</strong> <%= s.getAddress() %></p>
    </div>

    <%
        } else {
    %>

    <p>Student details not found.</p>

    <%
        }
    %>

    <div class="center">
        <a href="loginsuccess.jsp" class="button">Back to Dashboard</a>
    </div>

</div>

</body>
</html>
