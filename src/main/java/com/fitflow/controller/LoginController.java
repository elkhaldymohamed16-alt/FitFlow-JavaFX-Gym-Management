package com.fitflow.controller;

import com.fitflow.model.User;
import com.fitflow.service.AuthService;
import com.fitflow.util.SceneManager;
import com.fitflow.util.UserSession;
import com.fitflow.exception.InvalidCredentialsException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


public class LoginController {

    // UI elements linked to Login.fxml via Scene Builder
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginBtn;
    @FXML private Hyperlink registerLink;

    // Services provided from outside (Dependency Injection)
    private AuthService authService;
    private SceneManager sceneManager;

    // Setter methods for dependency injection
    public void setAuthService(AuthService authService) {
        this.authService = authService;
    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }


    @FXML
    public void initialize() {
        // According to our course requirements (TP5), we use Lambda expressions for events
        loginBtn.setOnAction(event -> {
            System.out.println("[UI] Attempting to login..."); // Log for debugging
            handleLogin();
        });

        registerLink.setOnAction(event -> {
            System.out.println("[UI] Moving to registration view.");
            handleShowRegister();
        });
    }

    /**
     * Logic to process the login attempt.
     */
    private void handleLogin() {
        // 1. Collect inputs
        String username = usernameField.getText();
        String password = passwordField.getText();

        // 2. Quick validation: check if fields are empty before calling the service
        // Students always do this to avoid unnecessary DB calls
        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Validation Error", "Please provide both username and password.");
            return;
        }

        try {
            // 3. Authenticate via Service Layer
            System.out.println("[Login] Checking credentials for: " + username);
            User user = authService.login(username, password);

            // 4. If authentication is successful, set the Session and redirect
            // Using Singleton pattern for the UserSession
            UserSession.getInstance().login(user);
            System.out.println("[Login] Success! User ID: " + user.getId());

            // Navigate to the main application view
            sceneManager.showMainView();

        } catch (InvalidCredentialsException e) {
            // Handling the specific exception we created for wrong credentials
            System.err.println("[Login] Authentication failed: " + e.getMessage());
            showAlert("Login Failed", e.getMessage());

        } catch (Exception e) {
            // Generic exception for DB connection errors or other issues
            System.err.println("[Login] Unexpected error: " + e.getMessage());
            e.printStackTrace(); // Printing for debugging during the project defense
            showAlert("System Error", "Something went wrong. Check your connection.");
        }
    }

    @FXML
    private void handleShowRegister() {
        // Switch to register screen
        sceneManager.showRegister();
    }

    /**
     * Reusable method to show JavaFX Error Alerts (Part of JavaFX Exercise)
     */
    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}