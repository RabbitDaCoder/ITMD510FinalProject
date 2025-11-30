package com.shop.controllers;

import com.shop.models.ProductDAO;
import com.shop.models.SalesDAO;
import com.shop.models.UserDAO;
import com.shop.utils.SceneLoader;
import com.shop.utils.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class AdminDashboardController {

    @FXML
    private Label productCount;

    @FXML
    private Label salesCount;

    @FXML
    private Label userCount;

    @FXML
    public void initialize() {
        // Load dashboard statistics
        loadDashboardData();
    }

    private void loadDashboardData() {
        // TODO: Load actual data from database
        productCount.setText(String.valueOf(ProductDAO.getTotalProducts()));
        salesCount.setText(String.valueOf(SalesDAO.getTotalSales()));
        userCount.setText(String.valueOf(UserDAO.getTotalUsers()));
    }

    @FXML
    public void goToDashboard(ActionEvent event) {
        loadView("/views/admin_dashboard.fxml", event);
    }

    @FXML
    public void goToProducts(ActionEvent event) {
        loadView("/views/products.fxml", event);
    }

    @FXML
    public void goToTransactions(ActionEvent event) {
        loadView("/views/transactions.fxml", event);
    }

    @FXML
    public void goToUsers(ActionEvent event) {
        loadView("/views/users.fxml", event);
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
