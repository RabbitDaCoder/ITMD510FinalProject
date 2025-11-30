package com.shop.controllers;

import com.shop.models.UserDAO;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddUserController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ChoiceBox<String> roleChoice;
    @FXML private Label errorLabel;

    @FXML
    public void initialize() {
        roleChoice.getItems().addAll("admin", "user");
        roleChoice.getSelectionModel().select("user");
    }

    @FXML
    private void createUser() {
        String username = usernameField.getText() != null ? usernameField.getText().trim() : "";
        String password = passwordField.getText() != null ? passwordField.getText().trim() : "";
        String role = roleChoice.getValue();

        if (username.isEmpty() || password.isEmpty() || role == null) {
            errorLabel.setText("All fields are required.");
            return;
        }

        boolean ok = UserDAO.createUser(username, password, role);
        if (!ok) {
            errorLabel.setText("Failed to create user (maybe username exists).");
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
