package com.shop.controllers;

import com.shop.models.Product;
import com.shop.models.ProductDAO;
import com.shop.models.SalesDAO;
import com.shop.utils.SceneLoader;
import com.shop.utils.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class UserProductController {

    @FXML private TableView<Product> table;
    @FXML private TableColumn<Product, Integer> colId;
    @FXML private TableColumn<Product, String> colName;
    @FXML private TableColumn<Product, Double> colPrice;
    @FXML private TableColumn<Product, Integer> colQty;

    @FXML private TextField qtyField;
    @FXML private Label errorLabel;

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        refreshTable();
    }

    private void refreshTable() {
        table.setItems(ProductDAO.getAllProducts());
    }

    @FXML
    private void buyProduct() {
        // Ensure user is logged in
        if (Session.getCurrentUser() == null) {
            errorLabel.setText("Please login again.");
            try {
                Stage stage = (Stage) table.getScene().getWindow();
                SceneLoader.load(stage, "/views/login.fxml");
            } catch (Exception ignored) {}
            return;
        }

        Product p = table.getSelectionModel().getSelectedItem();

        if (p == null) {
            errorLabel.setText("Select a product!");
            return;
        }

        if (qtyField.getText().isEmpty()) {
            errorLabel.setText("Enter quantity!");
            return;
        }

        try {
            int qty = Integer.parseInt(qtyField.getText());

            if (qty <= 0) {
                errorLabel.setText("Quantity must be positive!");
                return;
            }

            if (qty > p.getQuantity()) {
                errorLabel.setText("Not enough stock!");
                return;
            }

            double total = qty * p.getPrice();

            // Add sale for current user
            int userId = Session.getCurrentUser().getId();
            SalesDAO.addSale(userId, p.getId(), qty, total);

            // Update product stock
            ProductDAO.updateProduct(
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    p.getQuantity() - qty
            );

            refreshTable();
            errorLabel.setText("Purchase successful!");

        } catch (NumberFormatException e) {
            errorLabel.setText("Invalid quantity!");
        }
    }

    // BACK BUTTON
    @FXML
    private void goBack(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        SceneLoader.load(stage, "/views/user_dashboard.fxml");
    }
}
