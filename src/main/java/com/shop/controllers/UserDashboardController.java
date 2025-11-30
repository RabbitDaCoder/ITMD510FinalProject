package com.shop.controllers;

import com.shop.models.ProductDAO;
import com.shop.models.SalesDAO;
import com.shop.utils.SceneLoader;
import com.shop.utils.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class UserDashboardController {

    @FXML
    private Label productCount;

    @FXML
    private Label transactionCount;

    @FXML
    public void initialize() {
        // Load user dashboard statistics
        loadDashboardData();
    }

    private void loadDashboardData() {
        // TODO: Load actual data from database
        productCount.setText(String.valueOf(ProductDAO.getTotalProducts()));
        transactionCount.setText(String.valueOf(SalesDAO.getTotalSales()));
    }

    @FXML
    public void goToProducts(ActionEvent event) {
        loadView("/views/user_products.fxml", event);
    }

    @FXML
    public void goToTransactions(ActionEvent event) {
        loadView("/views/transactions.fxml", event);
    }

    @FXML
    public void logout(ActionEvent event) {
        Session.clear();
        loadView("/views/login.fxml", event);
    }

    private void loadView(String fxmlPath, ActionEvent event) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            SceneLoader.load(stage, fxmlPath);
        } catch (Exception e) {
            System.err.println("Error loading view: " + fxmlPath);
            e.printStackTrace();
        }
    }
}
