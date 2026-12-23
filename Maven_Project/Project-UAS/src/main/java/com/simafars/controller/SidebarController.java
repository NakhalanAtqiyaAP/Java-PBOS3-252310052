package com.simafars.controller;

import com.simafars.MainApp;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

public class SidebarController {

    public static String currentUsername = "admin";
    public static String currentRole = "Admin";

    @FXML private StackPane contentArea;

    @FXML private Button btnMenuDashboard;
    @FXML private Button btnMenuPengajuan;
    @FXML private Button btnMenuResiko;
    @FXML private Button btnMenuAsset;
    @FXML private Button btnMenuRuangan;
    @FXML private Button btnMenuKelolaPengajuan;
    @FXML private Button btnMenuPengguna;
    @FXML private Button btnMenuLaporan;

    @FXML
    public void initialize() {
        roleAcsess(currentRole);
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

    private void roleAcsess(String role) {
        visibilitySet(btnMenuPengajuan, false);
        visibilitySet(btnMenuResiko, false);
        visibilitySet(btnMenuAsset, false);
        visibilitySet(btnMenuRuangan, false);
        visibilitySet(btnMenuKelolaPengajuan, false);
        visibilitySet(btnMenuPengguna, false);
        visibilitySet(btnMenuLaporan, false);

        switch (role) {
            case "Administrator":
                visibilitySet(btnMenuPengajuan, true);
                visibilitySet(btnMenuResiko, true);
                visibilitySet(btnMenuAsset, true);
                visibilitySet(btnMenuRuangan, true);
                visibilitySet(btnMenuKelolaPengajuan, true);
                visibilitySet(btnMenuPengguna, true);
                visibilitySet(btnMenuLaporan, true);
                break;
            case "StaffRS":
                visibilitySet(btnMenuPengajuan, true);
                visibilitySet(btnMenuRuangan, true);
                visibilitySet(btnMenuAsset, true);
                visibilitySet(btnMenuKelolaPengajuan, true);
                break;
            case "Teknisi":
                visibilitySet(btnMenuPengajuan, true);
                visibilitySet(btnMenuRuangan, true);
                visibilitySet(btnMenuAsset, true);
                break;
            case "Manajemen":
                visibilitySet(btnMenuLaporan, true);
                visibilitySet(btnMenuRuangan, true);
                visibilitySet(btnMenuAsset, true);
                break;
        }
    }

    private void visibilitySet(Button btn, boolean show) {
        btn.setVisible(show);
        btn.setManaged(show);
    }

    private void setActiveMenu(Button activeButton) {
        Button[] allButtons = {
            btnMenuDashboard, btnMenuPengajuan, btnMenuResiko,
            btnMenuAsset, btnMenuRuangan, btnMenuKelolaPengajuan,
            btnMenuPengguna, btnMenuLaporan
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
    void handleMenuKelolaPengajuan(ActionEvent event) {
        setActiveMenu(btnMenuKelolaPengajuan);
        showInfo("Kelola Pengajuan");
    }

    @FXML
    void handleMenuResiko(ActionEvent event) {
        setActiveMenu(btnMenuResiko);
        showInfo("Persiapan Resiko");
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
    void handleMenuPerawat(ActionEvent event) {
        loadPage("PengajuanPage");
        setActiveMenu(btnMenuPengajuan);
    }

    @FXML
    void handleMenuPengguna(ActionEvent event) {
        loadPage("UserPage");
        setActiveMenu(btnMenuPengguna);
    }

    @FXML
    void handleMenuLaporan(ActionEvent event) {
        setActiveMenu(btnMenuLaporan);
        showInfo("Laporan");
    }

    private void showInfo(String menu) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Menu " + menu);
        alert.setHeaderText(menu);
        alert.setContentText("Halaman " + menu + " akan dimuat ke contentArea di tahap berikutnya.");
        alert.showAndWait();
    }
}
