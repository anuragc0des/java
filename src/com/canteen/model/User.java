package com.canteen.model;

import com.canteen.util.PasswordUtil;
import java.io.*;
import java.util.*;

public class User {
    private String username;
    private String passwordHash;
    private String fullName;
    private String rollNo;
    private String gender;
    private String email;
    private String phone;
    private String role;

    // Temporary in-memory storage (use database in production)
    private static Map<String, User> users = new HashMap<>();
    private static final String USERS_FILE = "users.json";

    static {
        loadUsers();
    }

    public User(String username, String passwordHash, String fullName, String rollNo,
                String gender, String email, String phone, String role) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.rollNo = rollNo;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
        this.role = role;
    }

    // Getters and Setters
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getFullName() { return fullName; }
    public String getRollNo() { return rollNo; }
    public String getGender() { return gender; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getRole() { return role; }

    // Static methods for user management
    public static boolean userExists(String username) {
        return users.containsKey(username);
    }

    public static void registerUser(String username, String password, String fullName,
                                    String rollNo, String gender, String email,
                                    String phone, String role) throws Exception {
        if (userExists(username)) {
            throw new Exception("Username already exists");
        }

        String passwordHash = PasswordUtil.hashPassword(password);
        User user = new User(username, passwordHash, fullName, rollNo, gender, email, phone, role);
        users.put(username, user);
        saveUsers();
    }

    public static User authenticate(String username, String password) throws Exception {
        User user = users.get(username);
        if (user != null && PasswordUtil.verifyPassword(password, user.passwordHash)) {
            return user;
        }
        return null;
    }

    public static User getUserByUsername(String username) {
        return users.get(username);
    }

    private static void saveUsers() {
        // In production, save to database
        // For now, just keep in memory
    }

    private static void loadUsers() {
        // In production, load from database
        // For demonstration, add a default user
        try {
            String defaultHash = PasswordUtil.hashPassword("password123");
            users.put("admin", new User("admin", defaultHash, "Admin User", "001",
                    "Male", "admin@canteen.com", "9999999999", "Staff"));
        } catch (Exception e) {
            System.err.println("Error initializing default user: " + e.getMessage());
        }
    }
}
