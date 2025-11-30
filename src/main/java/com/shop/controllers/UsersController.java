package com.shop.controllers;

import com.shop.models.User;
import com.shop.models.UserDAO;
import com.shop.utils.SceneLoader;
import com.shop.utils.Session;
import javafx.event.ActionEvent;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

public class UsersController {

    @FXML
    private TableView<User> usersTable;

    @FXML
    private TableColumn<User, Integer> colId;

    @FXML
    private TableColumn<User, String> colUsername;

    @FXML
    private TableColumn<User, String> colRole;

    public void initialize() {
        // Admin guard (defer until scene is ready to avoid nulls during initialize)
        Platform.runLater(() -> {
            if (Session.getCurrentUser() == null) {
                Stage stage = (Stage) usersTable.getScene().getWindow();
                SceneLoader.load(stage, "/views/login.fxml");
                return;
            }
            if (!"admin".equalsIgnoreCase(Session.getCurrentUser().getRole())) {
                Stage stage = (Stage) usersTable.getScene().getWindow();
                SceneLoader.load(stage, "/views/user_dashboard.fxml");
                return;
            }
        });

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));

        refreshUsers();
    }

    private void refreshUsers() {
        usersTable.setItems(UserDAO.getAllUsers());
    }

    // OPEN ADD USER DIALOG
    @FXML
    private void openAddUser() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/add_user.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root, 360, 320));
            stage.setTitle("Add User");
            stage.showAndWait();
            refreshUsers();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // OPEN EDIT USER DIALOG
    @FXML
    private void openEditUser() {
        User selected = usersTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a user to edit.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/edit_user.fxml"));
            Parent root = loader.load();
            EditUserController controller = loader.getController();
            controller.setUserData(selected);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root, 360, 340));
            stage.setTitle("Edit User");
            stage.showAndWait();
            refreshUsers();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE USER
    @FXML
    private void deleteSelectedUser() {
        User selected = usersTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a user to delete.");
            return;
        }
        // Prevent deleting yourself
        if (Session.getCurrentUser() != null && selected.getId() == Session.getCurrentUser().getId()) {
            showError("You cannot delete the currently logged-in user.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete user '" + selected.getUsername() + "'? This action cannot be undone.");
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean ok = UserDAO.deleteUser(selected.getId());
            if (ok) {
                refreshUsers();
            } else {
                showError("Failed to delete user.");
            }
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }

    // BACK BUTTON (Admin only view)
    @FXML
    private void goBack(ActionEvent event) {
        Stage stage = (Stage) usersTable.getScene().getWindow();
        SceneLoader.load(stage, "/views/admin_dashboard.fxml");
    }
}
