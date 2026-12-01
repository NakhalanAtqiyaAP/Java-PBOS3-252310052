package praktikum8;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class AppController {

    @FXML
    private TextField username;

    @FXML
    private TextField password;

    @FXML
    private void handleLogin() {
        String user = username.getText();
        String pass = password.getText();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Login");
        alert.setHeaderText(null);
        alert.setContentText("Username: " + user + "\nPassword: " + pass);
        alert.showAndWait();
    }
}