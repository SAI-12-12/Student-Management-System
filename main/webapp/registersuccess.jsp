
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Success</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f6fc;
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
    }

    .container {
        background-color: white;
        width: 380px;
        padding: 35px;
        text-align: center;
        border-radius: 10px;
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
    }

    .success-icon {
        font-size: 55px;
        color: #28a745;
        margin-bottom: 10px;
    }

    h2 {
        color: #1d3557;
    }

    p {
        color: #555;
        line-height: 1.6;
    }

    .button {
        display: block;
        margin-top: 15px;
        padding: 12px;
        background-color: #1d3557;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }

    .button:hover {
        background-color: #457b9d;
    }

    .register-button {
        background-color: #28a745;
    }

    .register-button:hover {
        background-color: #218838;
    }
</style>
</head>

<body>

<div class="container">

    <div class="success-icon">&#10004;</div>

    <h2>Registration Successful!</h2>

    <p>
        Your student details have been registered successfully.
        You can now log in using your registered email and password.
    </p>

    <a href="login.html" class="button">Login Now</a>

    <a href="register.html" class="button register-button">
        Register Another Student
    </a>

</div>

</body>
</html>
