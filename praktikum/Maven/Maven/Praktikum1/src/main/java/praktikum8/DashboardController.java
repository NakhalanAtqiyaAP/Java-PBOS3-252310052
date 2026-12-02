package praktikum8;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Side;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private HBox profileBox;

    @FXML
    private AnchorPane contentArea;

    private final ContextMenu profileMenu = new ContextMenu();

    @FXML
    public void initialize() {
        MenuItem itemProfile = new MenuItem("Lihat Profile");
        MenuItem itemSettings = new MenuItem("Pengaturan");
        MenuItem itemLogout = new MenuItem("Logout");

        itemProfile.setOnAction(e -> gantiHalaman("/praktikum8/profile.fxml"));
        itemSettings.setOnAction(e -> gantiHalaman("/praktikum8/settings.fxml"));
        itemLogout.setOnAction(e -> kembaliKeLogin(profileBox));

        profileMenu.getItems().addAll(itemProfile, itemSettings, itemLogout);
    }

    @FXML
    private void handleProfileClick(MouseEvent event) {
        if (profileMenu.isShowing()) {
            profileMenu.hide();
        } else {
            profileMenu.show(profileBox, Side.BOTTOM, 0, 5);
        }
    }

    @FXML
    private void handleBukaDashboard() {
        gantiHalaman("/praktikum8/dashboard.fxml");
    }

    @FXML
    private void handleBukaTugas() {
        gantiHalaman("/praktikum8/tugas.fxml");
    }

    @FXML
    private void handleBukaSettings() {
        gantiHalaman("/praktikum8/settings.fxml");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        kembaliKeLogin((Node) event.getSource());
    }

    private void gantiHalaman(String fxmlPath) {
        try {
            Parent halaman = FXMLLoader.load(getClass().getResource(fxmlPath));
            AnchorPane.setTopAnchor(halaman, 0.0);
            AnchorPane.setBottomAnchor(halaman, 0.0);
            AnchorPane.setLeftAnchor(halaman, 0.0);
            AnchorPane.setRightAnchor(halaman, 0.0);
            contentArea.getChildren().setAll(halaman);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void kembaliKeLogin(Node sumberNode) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/praktikum8/ui.fxml"));
            Stage stage = (Stage) sumberNode.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("LOGIN KIIS IBIK");
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}