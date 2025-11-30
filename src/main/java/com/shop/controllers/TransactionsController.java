package com.shop.controllers;

import com.shop.models.Sale;
import com.shop.models.SalesDAO;
import com.shop.utils.SceneLoader;
import com.shop.utils.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class TransactionsController {

    @FXML
    private TableView<Sale> salesTable;

    @FXML
    private TableColumn<Sale, Integer> colId;

    @FXML
    private TableColumn<Sale, Integer> colUserId;

    @FXML
    private TableColumn<Sale, Integer> colProductId;

    @FXML
    private TableColumn<Sale, Integer> colQuantity;

    @FXML
    private TableColumn<Sale, Double> colTotal;

    @FXML
    private TableColumn<Sale, String> colCreated;

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colUserId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colProductId.setCellValueFactory(new PropertyValueFactory<>("productId"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colCreated.setCellValueFactory(new PropertyValueFactory<>("createdAt"));

        salesTable.setItems(SalesDAO.getAllSales());
    }

    // BACK BUTTON
    @FXML
    private void goBack(ActionEvent event) {
        // If no user in session, return to login
        if (Session.getCurrentUser() == null) {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            SceneLoader.load(stage, "/views/login.fxml");
            return;
        }

        String role = Session.getCurrentUser().getRole();
        String target = "admin".equalsIgnoreCase(role)
                ? "/views/admin_dashboard.fxml"
                : "/views/user_dashboard.fxml";

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        SceneLoader.load(stage, target);
    }
}
