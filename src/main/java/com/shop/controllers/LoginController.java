package com.shop.controllers;

import com.shop.models.User;
import com.shop.models.UserDAO;
import com.shop.utils.AppConstants;
import com.shop.utils.SceneLoader;
import com.shop.utils.Session;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    public void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        
        // Database login for all users
        User user = UserDAO.login(username, password);
        if (user == null) {
            errorLabel.setText("Invalid username or password");
            return;
        }

        try {
            String view = user.getRole().equals("admin") ?
                    "/views/admin_dashboard.fxml" :
                    "/views/user_dashboard.fxml";

            // Set current session user
            Session.setCurrentUser(user);

            Stage stage = (Stage) usernameField.getScene().getWindow();
            SceneLoader.load(stage, view);
        } catch (Exception e) {
            errorLabel.setText("Error loading view");
            e.printStackTrace();
        }
    }

    @FXML
    public void goToSignup() {
        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();
            SceneLoader.load(stage, "/views/signup.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
