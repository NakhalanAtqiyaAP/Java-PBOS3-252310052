package com.simafars.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class DashboardController {

    @FXML private Label lblTitle;
    @FXML private Label lblUserInfo;
    @FXML private Label lblTotalAsset;
    @FXML private Label lblTotalRuangan;
    @FXML private Label lblTotalPengajuan;
    @FXML private Label lblTotalUser;

    @FXML private TableView<PengajuanRow> tblPengajuan;
    @FXML private TableColumn<PengajuanRow, String> coId;
    @FXML private TableColumn<PengajuanRow, String> coAsset;
    @FXML private TableColumn<PengajuanRow, String> coTeknisi;
    @FXML private TableColumn<PengajuanRow, String> coStatus;
    @FXML private TableColumn<PengajuanRow, String> coTanggal;

    @FXML
    public void initialize() {
        lblTitle.setText("Dashboard " + SidebarController.currentRole);
        lblUserInfo.setText(SidebarController.currentUsername + " - " + SidebarController.currentRole);

        lblTotalAsset.setText("142");
        lblTotalRuangan.setText("38");
        lblTotalPengajuan.setText("4");
        lblTotalUser.setText("24");

        coId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().id()));
        coAsset.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().asset()));
        coTeknisi.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().teknisi()));
        coStatus.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().status()));
        coTanggal.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().tanggal()));

        ObservableList<PengajuanRow> rows = FXCollections.observableArrayList(
            new PengajuanRow("PRW-001", "Ventilator Philips V60", "Agus Teknisi", "Dikerjakan", "20 Des 2026"),
            new PengajuanRow("PRW-002", "AC Central Daikin", "Rudi Teknisi", "Selesai", "19 Des 2026"),
            new PengajuanRow("PRW-003", "Defibrillator Zoll R", "Joko Teknisi", "Ditugaskan", "19 Des 2026"),
            new PengajuanRow("PRW-004", "Generator Darurat 250kVA", "Bambang Teknisi", "Dikerjakan", "18 Des 2026")
        );
        tblPengajuan.setItems(rows);
    }

    public record PengajuanRow(String id, String asset, String teknisi, String status, String tanggal) {}
}
