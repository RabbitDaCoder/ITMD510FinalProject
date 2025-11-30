package com.shop.controllers;

import com.shop.models.Product;
import com.shop.models.ProductDAO;
import com.shop.utils.SceneLoader;
import com.shop.utils.Session;
import javafx.event.ActionEvent;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ProductController {

    @FXML
    private TableView<Product> productTable;

    @FXML
    private TableColumn<Product, Integer> colId;

    @FXML
    private TableColumn<Product, String> colName;

    @FXML
    private TableColumn<Product, Double> colPrice;

    @FXML
    private TableColumn<Product, Integer> colQuantity;

    // LOAD TABLE
    public void initialize() {
        // Admin guard: only admins can access this view (defer to after scene init)
        Platform.runLater(() -> {
            if (Session.getCurrentUser() == null) {
                Stage stage = (Stage) productTable.getScene().getWindow();
                SceneLoader.load(stage, "/views/login.fxml");
                return;
            }
            if (!"admin".equalsIgnoreCase(Session.getCurrentUser().getRole())) {
                Stage stage = (Stage) productTable.getScene().getWindow();
                SceneLoader.load(stage, "/views/user_dashboard.fxml");
                return;
            }
        });
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        refreshProducts();
    }

    // REFRESH TABLE
    private void refreshProducts() {
        productTable.setItems(ProductDAO.getAllProducts());
    }

    // OPEN ADD PRODUCT POPUP
    @FXML
    private void openAddProduct() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/add_product.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root, 350, 350));
            stage.setTitle("Add Product");
            stage.showAndWait();

            refreshProducts();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // OPEN EDIT PRODUCT POPUP
    @FXML
    private void openEditProduct() {
        Product selected = productTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showError("Please select a product to edit.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/edit_product.fxml"));
            Parent root = loader.load();

            EditProductController controller = loader.getController();
            controller.setProductData(selected);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root, 350, 350));
            stage.setTitle("Edit Product");
            stage.showAndWait();

            refreshProducts();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE SELECTED PRODUCT
    @FXML
    private void deleteSelectedProduct() {
        Product selected = productTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showError("Please select a product to delete.");
            return;
        }

        boolean deleted = ProductDAO.deleteProduct(selected.getId());

        if (deleted) {
            refreshProducts();
        } else {
            showError("Failed to delete product.");
        }
    }

    // ERROR POPUP
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }

    // BACK BUTTON HANDLER (return to Admin Dashboard)
    @FXML
    private void goBack(ActionEvent event) {
        try {
            Stage stage = (Stage) productTable.getScene().getWindow();
            SceneLoader.load(stage, "/views/admin_dashboard.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
