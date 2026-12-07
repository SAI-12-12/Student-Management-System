
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    if (session.getAttribute("email") == null) {
        response.sendRedirect("login.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>

<style>
    * {
        box-sizing: border-box;
    }

    body {
        font-family: Arial, sans-serif;
        background-color: #dbeafe;
        margin: 0;
        padding: 20px;
    }

    .container {
        width: 450px;
        max-width: 100%;
        margin: 25px auto;
        padding: 30px;
        background-color: white;
        border-radius: 12px;
        box-shadow: 0 4px 15px rgba(0, 0, 0, 0.15);
    }

    h2 {
        text-align: center;
        color: #164e63;
        margin-bottom: 25px;
    }

    label {
        display: block;
        margin-top: 12px;
        margin-bottom: 5px;
        color: #333;
        font-weight: bold;
    }

    input,
    textarea {
        width: 100%;
        padding: 11px;
        margin-bottom: 10px;
        border: 1px solid #ccc;
        border-radius: 6px;
        font-size: 14px;
    }

    input:focus,
    textarea:focus {
        outline: none;
        border-color: #2563eb;
    }

    textarea {
        height: 85px;
        resize: vertical;
    }

    input[type="file"] {
        background-color: #f8fafc;
    }

    button {
        width: 100%;
        padding: 13px;
        margin-top: 15px;
        background-color: #2563eb;
        color: white;
        border: none;
        border-radius: 6px;
        font-size: 16px;
        cursor: pointer;
    }

    button:hover {
        background-color: #1d4ed8;
    }

    .success {
        padding: 12px;
        background-color: #dcfce7;
        color: #166534;
        text-align: center;
        border-radius: 6px;
        margin-bottom: 20px;
    }

    .back {
        display: block;
        margin-top: 20px;
        text-align: center;
        color: #2563eb;
        text-decoration: none;
    }

    .back:hover {
        text-decoration: underline;
    }

    #preview {
        display: none;
        width: 140px;
        height: 140px;
        object-fit: cover;
        margin: 10px auto;
        border-radius: 8px;
        border: 1px solid #ccc;
    }
</style>
</head>

<body>

<div class="container">

    <h2>Add Student Details</h2>

    <% if ("1".equals(request.getParameter("success"))) { %>
        <p class="success">
            Student added successfully!
        </p>
    <% } %>

    <form action="AddStudentServlet"
          method="post"
          enctype="multipart/form-data">

        <label for="name">Full Name</label>
        <input type="text"
               id="name"
               name="name"
               placeholder="Enter full name"
               required>

        <label for="email">Email</label>
        <input type="email"
               id="email"
               name="email"
               placeholder="Enter email address"
               required>

        <label for="password">Password</label>
        <input type="password"
               id="password"
               name="password"
               placeholder="Create password"
               required>

        <label for="course">Course</label>
        <input type="text"
               id="course"
               name="course"
               placeholder="Example: B.Tech CSE"
               required>

        <label for="phone">Phone Number</label>
        <input type="tel"
               id="phone"
               name="phone"
               placeholder="Enter phone number">

        <label for="address">Address</label>
        <textarea id="address"
                  name="address"
                  placeholder="Enter your address"></textarea>

        <label for="image">Student Image (Optional)</label>
        <input type="file"
               id="image"
               name="image"
               accept="image/jpeg,image/png,image/webp">

        <img id="preview" alt="Selected student image preview">

        <button type="submit">Add Student</button>

    </form>

    <a class="back" href="loginsuccess.jsp">
        Back to Dashboard
    </a>

</div>

<script>
    const imageInput = document.getElementById("image");
    const preview = document.getElementById("preview");

    imageInput.addEventListener("change", function () {
        const file = this.files[0];

        if (!file) {
            preview.style.display = "none";
            preview.removeAttribute("src");
            return;
        }

        const allowedTypes = [
            "image/jpeg",
            "image/png",
            "image/webp"
        ];

        if (!allowedTypes.includes(file.type)) {
            alert("Please select a JPG, PNG, or WEBP image.");
            this.value = "";
            preview.style.display = "none";
            preview.removeAttribute("src");
            return;
        }

        if (file.size > 5 * 1024 * 1024) {
            alert("Image size must be 5 MB or less.");
            this.value = "";
            preview.style.display = "none";
            preview.removeAttribute("src");
            return;
        }

        preview.src = URL.createObjectURL(file);
        preview.style.display = "block";
    });
</script>

</body>
</html>
