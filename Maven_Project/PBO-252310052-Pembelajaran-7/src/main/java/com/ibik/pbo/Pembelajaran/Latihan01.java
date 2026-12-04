package com.ibik.pbo.Pembelajaran;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Latihan01 extends Application {

    @Override
    public void start(Stage primaryStage) {
        Button btnHalo = new Button("ハロー");
        Button btnEveryone = new Button("ทุกคน");
        Button btnIbik = new Button("IBIK");

        btnHalo.setPrefWidth(85);
        btnEveryone.setPrefWidth(85);
        btnIbik.setPrefWidth(85);

        btnHalo.setOnAction(e -> showDialog(
                "You just click ハロー",
                "ハロー is a word for 'Hello'"
        ));

        btnEveryone.setOnAction(e -> showDialog(
                "You just click ทุกคน",
                "ทุกคน is a word for 'Everyone'"
        ));

        btnIbik.setOnAction(e -> showDialog(
                "You just click IBIK",
                "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'"
        ));

        HBox barisAtas = new HBox(15, btnHalo, btnEveryone);
        barisAtas.setAlignment(Pos.CENTER);

        VBox root = new VBox(12, barisAtas, btnIbik);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 320, 130);
        primaryStage.setTitle("Latihan 01");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void showDialog(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}