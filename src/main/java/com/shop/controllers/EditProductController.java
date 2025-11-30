package com.shop.controllers;

import com.shop.models.Product;
import com.shop.models.ProductDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditProductController {

    @FXML private TextField nameField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;
    @FXML private Label errorLabel;

    // keep reference to the product being edited
    private Product product;

    // This method is called by the ProductController after loading the FXML
    public void setProductData(Product product) {
        this.product = product;
        if (product != null) {
            nameField.setText(product.getName());
            priceField.setText(String.valueOf(product.getPrice()));
            quantityField.setText(String.valueOf(product.getQuantity()));
        }
    }

    @FXML
    private void saveChanges() {
        try {
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int qty = Integer.parseInt(quantityField.getText().trim());

            boolean ok = ProductDAO.updateProduct(product.getId(), name, price, qty);
            if (ok) {
                // close window
                Stage stage = (Stage) nameField.getScene().getWindow();
                stage.close();
            } else {
                errorLabel.setText("Failed to update product.");
            }
        } catch (NumberFormatException nfe) {
            errorLabel.setText("Invalid number format.");
        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setText("An error occurred.");
        }
    }

    @FXML
    private void cancel() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        stage.close();
    }
}
