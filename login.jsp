<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
    // If already logged in, redirect to home
    if (session.getAttribute("username") != null) {
        response.sendRedirect("home.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Digital Canteen</title>
</head>
<body>
<div class="container">
    <h2>Login</h2>

    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <p style="color:red;"><%= error %></p>
    <% } %>

    <% String success = (String) session.getAttribute("successMessage"); %>
    <% if (success != null) { 
           session.removeAttribute("successMessage"); %>
        <p style="color:green;"><%= success %></p>
    <% } %>

    <form method="post" action="loginServlet">
        Username: <input type="text" name="username" required><br><br>
        Password: <input type="password" name="password" required><br><br>
        <button type="submit">Login</button>
    </form>

    <p>Don't have an account? <a href="register.jsp">Register here</a></p>
</div>
</body>
</html>