
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Access Denied</title>

<style>
    * {
        box-sizing: border-box;
        margin: 0;
        padding: 0;
    }

    body {
        font-family: Arial, sans-serif;
        background: #f1f5f9;
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        padding: 20px;
    }

    .container {
        background: white;
        max-width: 480px;
        width: 100%;
        padding: 40px 30px;
        border-radius: 16px;
        text-align: center;
        box-shadow: 0 8px 30px rgba(0, 0, 0, 0.08);
    }

    .icon {
        width: 75px;
        height: 75px;
        line-height: 75px;
        margin: 0 auto 22px;
        border-radius: 50%;
        background: #fee2e2;
        color: #dc2626;
        font-size: 38px;
        font-weight: bold;
    }

    h1 {
        color: #1e293b;
        font-size: 27px;
        margin-bottom: 14px;
    }

    p {
        color: #64748b;
        font-size: 16px;
        line-height: 1.7;
        margin-bottom: 25px;
    }

    .button {
        display: inline-block;
        padding: 12px 24px;
        background: #2563eb;
        color: white;
        text-decoration: none;
        border-radius: 7px;
        font-weight: bold;
        transition: background 0.2s;
    }

    .button:hover {
        background: #1d4ed8;
    }

    .note {
        display: block;
        margin-top: 20px;
        font-size: 13px;
        color: #94a3b8;
    }
</style>
</head>

<body>

<div class="container">

    <div class="icon">&#10005;</div>

    <h1>Access Denied</h1>

    <p>
        You don't have permission to view all student records.
        This section is restricted to authorized administrators.
    </p>

    <a href="loginsuccess.jsp" class="button">
        Back to Dashboard
    </a>

    <span class="note">
        If you believe this is a mistake, please contact your administrator.
    </span>

</div>

</body>
</html>
