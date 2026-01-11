package com.fitflow.controller;

import com.fitflow.service.AuthService;
import com.fitflow.util.SceneManager;
import com.fitflow.exception.InvalidCredentialsException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


public class RegisterController {

    // FXML Components defined in Scene Builder
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Button registerBtn;
    @FXML private Hyperlink loginLink;

    // References to our service and scene manager
    private AuthService authService;
    private SceneManager sceneManager;

    // Manual Dependency Injection (Setters)
    public void setAuthService(AuthService authService) {
        this.authService = authService;
    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    @FXML
    public void initialize() {
        // Here we use Lambda expressions to handle button clicks (Requirement from TP5)
        registerBtn.setOnAction(event -> {
            System.out.println("Register button clicked..."); // Logging for debugging (Student style)
            handleRegister();
        });

        loginLink.setOnAction(event -> {
            handleShowLogin();
        });
    }

    /**
     * This method handles the logic of creating a new account.
     */
    private void handleRegister() {
        // 1. Getting data from the text fields
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();

        // 2. Simple manual validation check (Very common for students to do this)
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Please fill in all fields before registering!");
            return;
        }

        try {
            // 3. Calling the service to register the user
            authService.register(username, email, password);

            // Show success message
            showAlert(Alert.AlertType.INFORMATION, "Success", "Account created successfully! You can login now.");

            // Go back to login screen
            sceneManager.showLogin();

        } catch (InvalidCredentialsException e) {
            // Handling our custom exception (Requirement from the project files)
            showAlert(Alert.AlertType.ERROR, "Registration Failed", e.getMessage());
        } catch (Exception e) {
            // Generic error handling for unexpected issues (like DB connection)
            showAlert(Alert.AlertType.ERROR, "System Error", "Something went wrong: " + e.getMessage());
            e.printStackTrace(); // Printing the stack trace is common in development
        }
    }

    @FXML
    private void handleShowLogin() {
        // Redirecting the user to the Login view
        sceneManager.showLogin();
    }

    /**
     * Utility method to show JavaFX Alerts (Requirement from JavaFX Exercises)
     */
    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null); // Keep it simple without header
        alert.setContentText(content);
        alert.showAndWait();
    }
}