package com.shop.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneLoader {

    public static void load(Stage stage, String fxml) {
        try {
            Parent root = FXMLLoader.load(SceneLoader.class.getResource(fxml));
            Scene scene = stage.getScene();

            if (scene == null) {
                // First load for the stage
                if (AppConstants.USE_FIXED_SIZE) {
                    scene = new Scene(root, AppConstants.STAGE_WIDTH, AppConstants.STAGE_HEIGHT);
                } else {
                    // Create scene without fixed size; stage will preserve size across navigations
                    scene = new Scene(root);
                }
                stage.setScene(scene);
            } else {
                // Preserve current window size by reusing the existing Scene
                scene.setRoot(root);
            }

            // Attach global stylesheets if available (ensure present only once)
            ensureStylesheet(scene, "/css/styles.css");
            ensureStylesheet(scene, "/css/components.css");
            ensureStylesheet(scene, "/css/dashboard.css");
            ensureStylesheet(scene, "/css/auth.css");

            // Allow resizing and set optional minimum size
            stage.setResizable(true);
            stage.setMinWidth(AppConstants.MIN_WIDTH);
            stage.setMinHeight(AppConstants.MIN_HEIGHT);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void addStylesheet(Scene scene, String path) {
        try {
            var url = SceneLoader.class.getResource(path);
            if (url != null) {
                scene.getStylesheets().add(url.toExternalForm());
            }
        } catch (Exception ignored) {
            // ignore missing optional stylesheet
        }
    }

    private static void ensureStylesheet(Scene scene, String path) {
        try {
            var url = SceneLoader.class.getResource(path);
            if (url != null) {
                String css = url.toExternalForm();
                if (!scene.getStylesheets().contains(css)) {
                    scene.getStylesheets().add(css);
                }
            }
        } catch (Exception ignored) {
            // ignore missing optional stylesheet
        }
    }
}
