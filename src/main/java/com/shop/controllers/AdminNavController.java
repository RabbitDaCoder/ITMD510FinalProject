package com.shop.controllers;

import com.shop.utils.SceneLoader;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class AdminNavController {

    private Stage getStage(ActionEvent e) {
        return (Stage)((Node)e.getSource()).getScene().getWindow();
    }

    @FXML
    private void goDashboard(ActionEvent e) {
        SceneLoader.load(getStage(e), "/views/admin_dashboard.fxml");
    }

    @FXML
    private void goProducts(ActionEvent e) {
        SceneLoader.load(getStage(e), "/views/products.fxml");
    }

    @FXML
    private void goTransactions(ActionEvent e) {
        SceneLoader.load(getStage(e), "/views/transactions.fxml");
    }

    @FXML
    private void goUsers(ActionEvent e) {
        SceneLoader.load(getStage(e), "/views/users.fxml");
    }

    @FXML
    private void logout(ActionEvent e) {
        SceneLoader.load(getStage(e), "/views/login.fxml");
    }
}
