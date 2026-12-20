package com.simafars;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        setRoot("LoginPage", "SIM-AFARS - Login");
        primaryStage.show();
    }

    public static void setRoot(String fxmlName, String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(
            MainApp.class.getResource("/com/simafars/fxml/" + fxmlName + ".fxml")
        );
        Parent root = loader.load();
        primaryStage.setTitle(title);
        primaryStage.setScene(new Scene(root));
        primaryStage.centerOnScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
