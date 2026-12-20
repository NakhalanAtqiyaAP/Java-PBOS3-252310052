package com.simafars.controller;

import com.simafars.MainApp;
import java.io.IOException;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class DashboardController {
    public static String currentUser = "Admin";
    public static String currentRole = "Administrator";

    @FXML private Button btnMenuDashboard;
    @FXML private Button btnMenuPengajuan;
    @FXML private Button btnMenuResiko;
    @FXML private Button btnMenuAsset;
    @FXML private Button btnMenuRuangan;
    @FXML private Button btnMenuPerawat;
    @FXML private Button btnMenuPengguna;
    @FXML private Button btnMenuLaporan;

    @FXML
    private Label lblTotalAsset;

    @FXML
    private Label lblTotalPengajuan;

    @FXML
    private Label lblTotalRuangan;

    @FXML
    private Label lblTotalUser;

    @FXML
    private Label lblUserInfo;

    @FXML private TableView<PengajuanRow> tblPengajuan;
    @FXML private TableColumn<PengajuanRow, String> coId;
    @FXML private TableColumn<PengajuanRow, String> coAsset;
    @FXML private TableColumn<PengajuanRow, String> coTeknisi;
    @FXML private TableColumn<PengajuanRow, String> coStatus;
    @FXML private TableColumn<PengajuanRow, String> coTanggal;

    @FXML

    public void initialize(){
        lblUserInfo.setText(currentUser + " (" + currentRole + ")");
        loadRole(currentRole);
        loadData();
    }

    private void loadRole(String role){
        visibitySet(btnMenuPengguna, false);
        visibitySet(btnMenuPerawat, false);
        visibitySet(btnMenuResiko, false); 
        visibitySet(btnMenuAsset, false);
        visibitySet(btnMenuRuangan, false);
        visibitySet(btnMenuLaporan, false);

        switch(role){
            case "Administrator":
                visibitySet(btnMenuPengguna, true);
                visibitySet(btnMenuPerawat, true);
                visibitySet(btnMenuResiko, true); 
                visibitySet(btnMenuAsset, true);
                visibitySet(btnMenuRuangan, true);
                visibitySet(btnMenuLaporan, true);
                break;
            case "Teknisi":
                visibitySet(btnMenuPengajuan, true);
                break;
            case "Perawat":
                visibitySet(btnMenuPengajuan, true);
                break;
            default:
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Role tidak dikenali");
                alert.setContentText("Role: " + role + " tidak dikenali.");
                alert.showAndWait();
        }

    }

    private void visibitySet(Button btn, boolean visible){
        btn.setVisible(visible);
        btn.setManaged(visible);
    }

    private void loadData(){
        lblTotalAsset.setText("122");
        lblTotalRuangan.setText("40");
        lblTotalPengajuan.setText("12");
        lblTotalUser.setText("30");

        coId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().id()));        
        coAsset.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().asset()));        
        coTeknisi.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().teknisi()));        
        coStatus.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().status()));        
        coTanggal.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().tanggal())); 
        
        ObservableList<PengajuanRow> data = FXCollections.observableArrayList(
            new PengajuanRow("1", "Asset A", "Teknisi 1", "Pending", "2024-06-01"),
            new PengajuanRow("2", "Asset B", "Teknisi 2", "Approved", "2024-06-02"),
            new PengajuanRow("3", "Asset C", "Teknisi 3", "Rejected", "2024-06-03")
        );
        tblPengajuan.setItems(data);
    }

    @FXML
    void handleMenuLaporan(ActionEvent event) {

    }

    @FXML
    void handleLogout(ActionEvent event) throws IOException {
        MainApp.setRoot("LoginPage", "Login");

    }

    @FXML
    void handleMenuAsset(ActionEvent event) {
        showInfo("Kelola Asset");
    }

    @FXML
    void handleMenuDashboard(ActionEvent event) {

    }

    @FXML
    void handleMenuPengajuan(ActionEvent event) {
        showInfo("Kelola Pengajuan");
    }

    @FXML
    void handleMenuPengguna(ActionEvent event) {
        showInfo("Kelola Pengguna");
    }

    @FXML
    void handleMenuPerawat(ActionEvent event) {
        showInfo("Kelola Perawat");
    }

    @FXML
    void handleMenuResiko(ActionEvent event) {
        showInfo("Kelola Resiko");
    }

    @FXML
    void handleMenuRuangan(ActionEvent event) {
        showInfo("Kelola Ruangan");
    }

    private void showInfo(String menu) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText("Menu: " + menu);
        alert.setContentText("You have selected the " + menu + " menu.");
        alert.showAndWait();
    }

    public record PengajuanRow(String id, String asset, String teknisi, String status, String tanggal) {}
}
