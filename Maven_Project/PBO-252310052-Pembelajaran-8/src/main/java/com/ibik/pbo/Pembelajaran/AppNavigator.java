package com.ibik.pbo.Pembelajaran;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppNavigator {
    private final Stage stage;

    public AppNavigator(Stage stage) {
        this.stage = stage;
    }

    public void show(String fxml, String title, double width, double height) throws IOException {
        FXMLLoader loader = new FXMLLoader(Latihan08.class.getResource(fxml));
        Parent root = loader.load();
        Object controller = loader.getController();
        if (controller instanceof NavigableController navigableController) {
            navigableController.setNavigator(this);
        }
        stage.setTitle(title);
        stage.setScene(new Scene(root, width, height));
        stage.centerOnScreen();
        stage.show();
    }
}
