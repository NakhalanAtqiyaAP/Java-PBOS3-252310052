package com.ibik.pbo.Pembelajaran;

import java.io.IOException;
import java.sql.SQLException;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class Latihan08 extends Application {
    @Override
    public void start(Stage stage) {
        try {
            DatabaseSchema.initialize();
            new AppNavigator(stage).show("/com/ibik/pbo/Pembelajaran/login.fxml", "Login", 400, 260);
        } catch (SQLException | IOException exception) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database error");
            alert.setHeaderText("Aplikasi tidak dapat dimulai");
            alert.setContentText(exception.getMessage());
            alert.showAndWait();
            Platform.exit();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
