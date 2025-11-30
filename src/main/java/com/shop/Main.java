package com.shop;

import com.shop.models.DBConnect;
import com.shop.utils.AppConstants;
import com.shop.utils.SceneLoader;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        try {
            // More robust resource loading with error checking
            URL fxmlLocation = getClass().getResource("/views/login.fxml");

            if (fxmlLocation == null) {
                System.err.println("ERROR: Cannot find login.fxml file!");
                System.err.println("Make sure the file is located at: src/main/resources/views/login.fxml");
                return;
            }

            stage.setTitle("Retail Shop Management System");
            // Allow resizing; SceneLoader preserves current size across navigations
            stage.setResizable(true);
            // Use centralized loader to ensure global styles are applied
            SceneLoader.load(stage, "/views/login.fxml");

        } catch (Exception e) {
            System.err.println("ERROR: Failed to load the application!");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Test MySQL connection
        System.out.println("Testing MySQL connection...");

        if (DBConnect.getConnection() != null) {
            System.out.println("SUCCESS: Connected!");
        } else {
            System.out.println("ERROR: Could not connect.");
        }

        launch();
    }
}