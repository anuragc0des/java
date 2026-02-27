<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
    String username = (String) session.getAttribute("username");
    String role = (String) session.getAttribute("role");

    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Home - Digital Canteen</title>
</head>
<body>

    <h2>Welcome, <%= username %>!</h2>
    <p>Role: <%= role %></p>

    <br>
    <form method="post" action="logoutServlet" style="display:inline;">
        <button type="submit">Logout</button>
    </form>

</body>
</html>