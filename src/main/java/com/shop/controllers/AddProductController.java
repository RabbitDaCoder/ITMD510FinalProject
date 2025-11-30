package com.shop.controllers;

import com.shop.models.ProductDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddProductController {

    @FXML private TextField nameField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;
    @FXML private Label errorLabel;

    @FXML
    private void saveProduct() {
        try {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int qty = Integer.parseInt(quantityField.getText());

            boolean ok = ProductDAO.addProduct(name, price, qty);

            if (ok) {
                ((Stage) nameField.getScene().getWindow()).close();
            } else {
                errorLabel.setText("Failed to add product!");
            }

        } catch (Exception e) {
            errorLabel.setText("Invalid input!");
        }
    }
}
