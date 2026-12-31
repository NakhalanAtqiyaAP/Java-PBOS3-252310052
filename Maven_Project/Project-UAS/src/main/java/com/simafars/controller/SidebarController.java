package com.simafars.controller;

import com.simafars.MainApp;
import com.simafars.auth.AccessControl;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

public class SidebarController {

    public static String currentUsername = "admin";
    public static String currentRole = "ADMIN";

    @FXML private StackPane contentArea;
    @FXML private Button btnMenuDashboard;
    @FXML private Button btnMenuAsset;
    @FXML private Button btnMenuRuangan;
    @FXML private Button btnMenuKelolaPengajuan;
    @FXML private Button btnMenuPengajuan;
    @FXML private Button btnMenuPengguna;
    @FXML private Button btnMenuLaporan;

    @FXML
    public void initialize() {
        applyRoleAccess(currentRole);
        loadPage("DashboardPage");
        setActiveMenu(btnMenuDashboard);
    }

    private void loadPage(String fileName) {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/simafars/fxml/" + fileName + ".fxml")
            );
            Parent view = loader.load();
            contentArea.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void applyRoleAccess(String role) {
        visibilitySet(btnMenuDashboard, AccessControl.canViewDashboard(role));
        visibilitySet(btnMenuAsset, AccessControl.canViewAsset(role));
        visibilitySet(btnMenuRuangan, AccessControl.canViewRuangan(role));
        visibilitySet(btnMenuPengajuan, AccessControl.canViewPengajuan(role));
        visibilitySet(btnMenuKelolaPengajuan, AccessControl.canViewKelolaPengajuan(role));
        visibilitySet(btnMenuPengguna, AccessControl.canViewPengguna(role));
        visibilitySet(btnMenuLaporan, AccessControl.canViewLaporan(role));
    }

    private void visibilitySet(Button btn, boolean show) {
        btn.setVisible(show);
        btn.setManaged(show);
    }

    private void setActiveMenu(Button activeButton) {
        Button[] allButtons = {
            btnMenuDashboard,
            btnMenuAsset, btnMenuRuangan, btnMenuKelolaPengajuan,
            btnMenuPengajuan, btnMenuPengguna, btnMenuLaporan
        };
        for (Button btn : allButtons) {
            btn.setStyle("-fx-background-color: transparent; -fx-background-radius: 6px;");
        }
        activeButton.setStyle("-fx-background-color: #0e7490; -fx-background-radius: 6px;");
    }

    @FXML
    void handleLogout(ActionEvent event) throws IOException {
        MainApp.setRoot("LoginPage", "SIM-AFARS - Login");
    }

    @FXML
    void handleMenuDashboard(ActionEvent event) {
        loadPage("DashboardPage");
        setActiveMenu(btnMenuDashboard);
    }

    @FXML
    void handleMenuPengajuan(ActionEvent event) {
        loadPage("PengajuanPage");
        setActiveMenu(btnMenuPengajuan);
    }

    @FXML
    void handleMenuKelolaPengajuan(ActionEvent event) {
        loadPage("KelolaPengajuanPage");
        setActiveMenu(btnMenuKelolaPengajuan);
    }

    @FXML
    void handleMenuAsset(ActionEvent event) {
        loadPage("AssetPage");
        setActiveMenu(btnMenuAsset);
    }

    @FXML
    void handleMenuRuangan(ActionEvent event) {
        loadPage("RuanganPage");
        setActiveMenu(btnMenuRuangan);
    }

    @FXML
    void handleMenuPengguna(ActionEvent event) {
        loadPage("UserPage");
        setActiveMenu(btnMenuPengguna);
    }

    @FXML
    void handleMenuLaporan(ActionEvent event) {
        loadPage("LaporanPage");
        setActiveMenu(btnMenuLaporan);
    }
}
