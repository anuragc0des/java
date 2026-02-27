package com.canteen.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.canteen.model.User;
import com.canteen.util.ValidationUtil;

@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Get and sanitize input
            String fullName = ValidationUtil.sanitizeInput(request.getParameter("fullName"));
            String rollNo = ValidationUtil.sanitizeInput(request.getParameter("rollNo"));
            String gender = ValidationUtil.sanitizeInput(request.getParameter("gender"));
            String username = ValidationUtil.sanitizeInput(request.getParameter("username"));
            String password = request.getParameter("password");
            String confirmPassword = request.getParameter("confirmPassword");
            String email = ValidationUtil.sanitizeInput(request.getParameter("email"));
            String phone = ValidationUtil.sanitizeInput(request.getParameter("phone"));
            String role = ValidationUtil.sanitizeInput(request.getParameter("role"));

            // Validate all fields
            if (!ValidationUtil.isValidName(fullName)) {
                request.setAttribute("error", "Full name must be at least 2 characters");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            if (!ValidationUtil.isNotEmpty(rollNo)) {
                request.setAttribute("error", "Roll number is required");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            if (!ValidationUtil.isNotEmpty(gender)) {
                request.setAttribute("error", "Gender is required");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            if (!ValidationUtil.isValidUsername(username)) {
                request.setAttribute("error", "Username must be 3-20 characters (alphanumeric and underscore only)");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            if (!ValidationUtil.isValidPassword(password)) {
                request.setAttribute("error", "Password must be at least 6 characters");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            if (!password.equals(confirmPassword)) {
                request.setAttribute("error", "Passwords do not match");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            if (!ValidationUtil.isValidEmail(email)) {
                request.setAttribute("error", "Invalid email format");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            if (!ValidationUtil.isValidPhone(phone)) {
                request.setAttribute("error", "Phone number must be 10 digits");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            if (!role.equals("Student") && !role.equals("Staff")) {
                request.setAttribute("error", "Invalid role selected");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            // Check if username already exists
            if (User.userExists(username)) {
                request.setAttribute("error", "Username already exists. Please choose another.");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            // Register user
            User.registerUser(username, password, fullName, rollNo, gender, email, phone, role);

            // Set success message and redirect
            HttpSession session = request.getSession();
            session.setAttribute("successMessage", "Registration Successful! Please login.");
            response.sendRedirect("login.jsp");

        } catch (Exception e) {
            request.setAttribute("error", "Registration failed: " + e.getMessage());
            e.printStackTrace();
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("register.jsp");
    }
}
