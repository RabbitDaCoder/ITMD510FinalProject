package com.shop.controllers;

import com.shop.models.User;
import com.shop.models.UserDAO;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditUserController {

    private int userId;

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField; // optional
    @FXML private ChoiceBox<String> roleChoice;
    @FXML private Label errorLabel;

    @FXML
    public void initialize() {
        roleChoice.getItems().addAll("admin", "user");
    }

    public void setUserData(User user) {
        this.userId = user.getId();
        usernameField.setText(user.getUsername());
        // don't set password
        roleChoice.getSelectionModel().select(user.getRole() != null ? user.getRole() : "user");
    }

    @FXML
    private void saveUser() {
        String username = usernameField.getText() != null ? usernameField.getText().trim() : "";
        String role = roleChoice.getValue();
        String pwd = passwordField.getText();
        String passwordOrNull = (pwd != null && !pwd.trim().isEmpty()) ? pwd.trim() : null;

        if (username.isEmpty() || role == null) {
            errorLabel.setText("Username and role are required.");
            return;
        }

        boolean ok = UserDAO.updateUser(userId, username, role, passwordOrNull);
        if (!ok) {
            errorLabel.setText("Failed to update user.");
            return;
        }

        close();
    }

    @FXML
    private void cancel() {
        close();
    }

    private void close() {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.close();
    }
}
