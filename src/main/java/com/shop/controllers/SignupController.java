package com.shop.controllers;

import com.shop.models.UserDAO;
import com.shop.utils.SceneLoader;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class SignupController {

    private static final double STAGE_WIDTH = 360; // unused after SceneLoader adoption
    private static final double STAGE_HEIGHT = 650; // unused after SceneLoader adoption

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Label errorLabel;

    @FXML
    public void handleRegister() {

        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String confirm = confirmPasswordField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            errorLabel.setText("All fields are required.");
            return;
        }

        if (!password.equals(confirm)) {
            errorLabel.setText("Passwords do not match.");
            return;
        }

        boolean success = UserDAO.register(username, password);

        if (!success) {
            errorLabel.setText("Username already taken.");
            return;
        }

        // successful signup → go back to login screen
        goToLogin();
    }

    @FXML
    public void goToLogin() {
        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();
            SceneLoader.load(stage, "/views/login.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
