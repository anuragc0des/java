<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - Digital Canteen</title>
</head>
<body>
<div class="container">
    <h2>Register</h2>

    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <p style="color:red;"><%= error %></p>
    <% } %>

    <form method="post" action="registerServlet">

        Full Name: <input type="text" name="fullName" required><br><br>
        Roll No: <input type="text" name="rollNo" required><br><br>
        Gender:
        <input type="radio" name="gender" value="Male" required>Male
        <input type="radio" name="gender" value="Female">Female
        <input type="radio" name="gender" value="Other">Other
        <br><br>

        Username: <input type="text" name="username" placeholder="3-20 alphanumeric" required><br><br>
        Password: <input type="password" name="password" placeholder="Min 6 characters" required><br><br>
        Confirm Password: <input type="password" name="confirmPassword" required><br><br>
        Email: <input type="email" name="email" required><br><br>
        Phone: <input type="tel" name="phone" placeholder="10 digits" required><br><br>

        Role:
        <select name="role" required>
            <option value="">-- Select Role --</option>
            <option value="Student">Student</option>
            <option value="Staff">Staff</option>
        </select><br><br>

        <button type="submit">Register</button>
    </form>

    <p>Already have an account? <a href="login.jsp">Login here</a></p>
</div>
</body>
</html>