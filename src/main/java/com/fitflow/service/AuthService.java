package com.fitflow.service;

import com.fitflow.dao.UserDAO;
import com.fitflow.model.User;
import com.fitflow.exception.FitFlowException;
import com.fitflow.exception.InvalidCredentialsException;

public class AuthService {

    // The DAO is final because we initialize it once via constructor injection
    private final UserDAO userDAO;

    // Constructor for dependency injection
    public AuthService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    /**
     * Logic for registering a new user with validation.
     */
    public void register(String username, String email, String password) throws FitFlowException, InvalidCredentialsException {

        System.out.println("[Service] Starting registration process for: " + username);

        // 1. Basic Validation (Manual Checks)
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidCredentialsException("Username is required and cannot be empty.");
        }

        // Normalizing data: trim spaces and convert to lowercase for case-insensitive login
        String normalizedUsername = username.trim().toLowerCase();
        String trimmedEmail = (email != null) ? email.trim() : "";

        // 2. Email Format Check (Simple student-style validation)
        if (!trimmedEmail.contains("@") || !trimmedEmail.contains(".")) {
            throw new InvalidCredentialsException("The email format is invalid (must contain @ and .)");
        }

        // 3. Password Security Check
        if (password == null || password.length() < 4) {
            throw new InvalidCredentialsException("For security, password must be at least 4 characters.");
        }

        // 4. Database Check: Is the username already in use?
        // We call the DAO to check this
        if (userDAO.isUsernameTaken(normalizedUsername)) {
            System.out.println("[Service] Registration failed: Username " + normalizedUsername + " is already taken.");
            throw new InvalidCredentialsException("This username is already taken. Please choose another one.");
        }

        // 5. Creating the User object and saving it via DAO
        User newUser = new User(normalizedUsername, trimmedEmail, password);
        userDAO.register(newUser);

        System.out.println("[Service] User registered successfully in the system.");
    }

    /**
     * Logic for user login.
     */
    public User login(String username, String password) throws FitFlowException, InvalidCredentialsException {

        // Validation before hitting the database
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidCredentialsException("Please enter your username.");
        }

        String normalizedUsername = username.trim().toLowerCase();
        System.out.println("[Service] Attempting login for: " + normalizedUsername);

        // Calling DAO to find the user in PostgreSQL
        User user = userDAO.login(normalizedUsername, password);

        // If DAO returns null, it means credentials don't match
        if (user == null) {
            System.err.println("[AuthService] Login failed - Incorrect credentials for: " + normalizedUsername);
            throw new InvalidCredentialsException("Invalid username or password. Please try again.");
        }

        System.out.println("[Service] Login successful for user ID: " + user.getId());
        return user;
    }
}