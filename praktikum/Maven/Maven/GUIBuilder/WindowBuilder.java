import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class WindowBuilder extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("My Awesome Window");

        Pane pane = new Pane();
        pane.setPrefSize(928, 467);
        pane.setStyle("-fx-background-color: #1e1e1e;");

        Button button1 = new Button("Tidak");
        button1.setLayoutX(248.00);
        button1.setLayoutY(204.00);
        button1.setPrefWidth(181.00);
        button1.setPrefHeight(53.00);
        button1.setDisable(false);
        button1.setFont(Font.loadFont(getClass().getResourceAsStream("/resources/fonts/Lato.ttf"), 14.00));
        button1.setStyle("-fx-background-color: #2e2e2e; -fx-text-fill: #D9D9D9; -fx-border-color: #979797; -fx-border-radius: 4px; -fx-background-radius: 4px; -fx-border-width: 1px;");
        button1.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> { button1.setBackground(new Background(new BackgroundFill(Color.web("#232323"), new CornerRadii(4.00), null))); });
        button1.addEventFilter(MouseEvent.MOUSE_RELEASED, e -> { button1.setBackground(new Background(new BackgroundFill(Color.web("#2e2e2e"), new CornerRadii(4.00), null))); });
        pane.getChildren().add(button1);

        Label element2 = new Label("Lengserkan prabowo?");
        element2.setLayoutX(-337);
        element2.setLayoutY(-130.3125);
        element2.setPrefWidth(170);
        element2.setPrefHeight(59);
        element2.setFont(Font.loadFont(getClass().getResourceAsStream("/resources/fonts/Lato.ttf"), 36.00));
        element2.setStyle("-fx-text-fill: #D9D9D9;");
        pane.getChildren().add(element2);

        Label element3 = new Label("Turunkan Rezim Prabowo?");
        element3.setLayoutX(381);
        element3.setLayoutY(160.6875);
        element3.setPrefWidth(228);
        element3.setPrefHeight(33);
        element3.setFont(Font.loadFont(getClass().getResourceAsStream("/resources/fonts/Lato.ttf"), 14.00));
        element3.setStyle("-fx-text-fill: #D9D9D9;");
        pane.getChildren().add(element3);

        Button element5 = new Button("Ya");
        element5.setLayoutX(469.00);
        element5.setLayoutY(206.00);
        element5.setPrefWidth(166.00);
        element5.setPrefHeight(55.00);
        element5.setDisable(false);
        element5.setFont(Font.loadFont(getClass().getResourceAsStream("/resources/fonts/Lato.ttf"), 14.00));
        element5.setStyle("-fx-background-color: #2e2e2e; -fx-text-fill: #D9D9D9; -fx-border-color: #979797; -fx-border-radius: 4px; -fx-background-radius: 4px; -fx-border-width: 1px;");
        element5.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> { element5.setBackground(new Background(new BackgroundFill(Color.web("#232323"), new CornerRadii(4.00), null))); });
        element5.addEventFilter(MouseEvent.MOUSE_RELEASED, e -> { element5.setBackground(new Background(new BackgroundFill(Color.web("#2e2e2e"), new CornerRadii(4.00), null))); });
        pane.getChildren().add(element5);

        Scene scene = new Scene(pane, 928, 467);
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}