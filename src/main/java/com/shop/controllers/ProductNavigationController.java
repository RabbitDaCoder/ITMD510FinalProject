package com.shop.controllers;

import com.shop.utils.AppConstants;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.Node;

public class ProductNavigationController {

    @FXML
    public void goToDashboard(ActionEvent event) {
        loadView("/views/dashboard.fxml", event);
    }

    @FXML
    public void goToTransactions(ActionEvent event) {
        loadView("/views/transactions.fxml", event);
    }

    @FXML
    public void goToAdmin(ActionEvent event) {
        loadView("/views/admin.fxml", event);
    }

    @FXML
    public void logout(ActionEvent event) {
        loadView("/views/login.fxml", event);
    }

    private void loadView(String fxmlPath, ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, AppConstants.STAGE_WIDTH, AppConstants.STAGE_HEIGHT);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
