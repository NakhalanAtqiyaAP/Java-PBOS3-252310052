package com.simafars.controller;

import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class AssetController {

    @FXML
    private Button btnAddAsset;

    @FXML
    private ComboBox<?> cbKategori;

    @FXML
    private ComboBox<?> cbKondisi;

    @FXML
    private ComboBox<?> cbRuangan;

    @FXML
    private TableColumn<?, ?> colAksi;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colKategori;

    @FXML
    private TableColumn<?, ?> colKondisi;

    @FXML
    private TableColumn<?, ?> colKritikasitas;

    @FXML
    private TableColumn<?, ?> colNamaAsset;

    @FXML
    private TableColumn<?, ?> colRuangan;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private Label lblTitle;

    @FXML
    private Label lblUserInfo;

    @FXML
    private TableView<?> tblPengajuan;

    @FXML
    private TextField txtSearch;

    @FXML
    void handleAddAsset(ActionEvent event) {

    }

}
