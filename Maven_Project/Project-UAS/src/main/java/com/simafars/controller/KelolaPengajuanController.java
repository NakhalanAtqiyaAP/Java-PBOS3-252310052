package com.simafars.controller;

import java.io.File;
import java.util.Optional;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;

public class KelolaPengajuanController {

    @FXML private ComboBox<String> cbUrgensi;
    @FXML private ComboBox<String> cbAsset;
    @FXML private ComboBox<String> cbRuangan;

    @FXML private TableColumn<PengajuanRow, Void> colAksi;
    @FXML private TableColumn<PengajuanRow, String> colId;
    @FXML private TableColumn<PengajuanRow, String> colPengajuan;
    @FXML private TableColumn<PengajuanRow, String> colDeskripsi;
    @FXML private TableColumn<PengajuanRow, String> colAsset;
    @FXML private TableColumn<PengajuanRow, String> colDokumentasi;
    @FXML private TableColumn<PengajuanRow, String> colRuangan;
    @FXML private TableColumn<PengajuanRow, String> colUrgensi;
    @FXML private TableColumn<PengajuanRow, String> colStatus;
    @FXML private TableColumn<PengajuanRow, String> colUser;

    @FXML private Label lblTitle;
    @FXML private Label lblUserInfo;
    @FXML private TableView<PengajuanRow> tblKelolaPengajuan;
    @FXML private TextField txtSearch;

    private final ObservableList<PengajuanRow> masterData = FXCollections.observableArrayList();
    private FilteredList<PengajuanRow> filteredData;
    private boolean canManage;

    private final ObservableList<String> listUrgensi = FXCollections.observableArrayList(
        "Rendah", "Sedang", "Tinggi", "Kritis"
    );
    private final ObservableList<String> listAsset = FXCollections.observableArrayList(
        "Alat Medis", "Fasilitas HVAC", "Alat Sterilisasi", "MEP / Utilitas"
    );
    private final ObservableList<String> listRuangan = FXCollections.observableArrayList(
        "ICU - Lantai 2", "UGD - Bed 3", "Ruang Operasi 1", "Ruang Sterilisasi", "Ruang Utilitas MEP"
    );
    private final ObservableList<String> listStatus = FXCollections.observableArrayList(
        "Menunggu", "Diproses", "Selesai", "Ditolak"
    );

    @FXML
    public void initialize() {
        String role = SidebarController.currentRole;
        canManage = "Administrator".equalsIgnoreCase(role) || "Staffrs".equalsIgnoreCase(role);

        lblUserInfo.setText(SidebarController.currentUsername + " - " + SidebarController.currentRole);

        // Semua user yang boleh mengajukan tetap bisa melihat tombol tambah pengajuan
        // Kolom aksi (Edit/Ubah Status) hanya untuk Administrator atau Staffrs
        colAksi.setVisible(canManage);

        setupColumn();
        loadData();
        setupFilter();
        setupRowClick();

        if (canManage) {
            setupActionColumn();
        }
    }

    private void setupColumn() {
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));
        colPengajuan.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPengajuan()));
        colDeskripsi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDeskripsi()));
        colRuangan.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRuangan()));
        colAsset.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAsset()));
        colDokumentasi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDokumentasi()));
        colUrgensi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getUrgensi()));
        colUser.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAksesUser()));
        colStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
    }

    private void setupRowClick() {
        tblKelolaPengajuan.setRowFactory(tv -> {
            TableRow<PengajuanRow> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 2) {
                    showDetailModal(row.getItem());
                }
            });
            return row;
        });
    }

    private void showDetailModal(PengajuanRow pengajuan) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Detail Pengajuan - " + pengajuan.getId());
        dialog.setHeaderText(pengajuan.getPengajuan());
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 24, 12, 24));

        int rowIndex = 0;
        grid.addRow(rowIndex++, new Label("ID Pengajuan:"), new Label(pengajuan.getId()));
        grid.addRow(rowIndex++, new Label("Judul Pengajuan:"), new Label(pengajuan.getPengajuan()));
        grid.addRow(rowIndex++, new Label("Deskripsi:"), new Label(pengajuan.getDeskripsi()));
        grid.addRow(rowIndex++, new Label("Ruangan:"), new Label(pengajuan.getRuangan()));
        grid.addRow(rowIndex++, new Label("Aset:"), new Label(pengajuan.getAsset()));
        grid.addRow(rowIndex++, new Label("Dokumentasi:"), new Label(pengajuan.getDokumentasi()));
        grid.addRow(rowIndex++, new Label("Urgensi:"), new Label(pengajuan.getUrgensi()));
        grid.addRow(rowIndex++, new Label("Status:"), new Label(pengajuan.getStatus()));
        grid.addRow(rowIndex++, new Label("Pengaju / Akses:"), new Label(pengajuan.getAksesUser()));

        dialog.getDialogPane().setContent(grid);
        dialog.showAndWait();
    }

    private void loadData() {
        masterData.addAll(
            new PengajuanRow("PGJ-001", "Perbaikan Sterilizer", "Sterilizer Model X tidak mencapai suhu optimal", "Ruang Sterilisasi", "Alat Sterilisasi", "sterilizer_error.jpg", "Tinggi", "Menunggu", "admin"),
            new PengajuanRow("PGJ-002", "Servis AC Ruang Operasi", "AC Unit Model Y bocor air ke lantai", "Ruang Operasi 1", "Fasilitas HVAC", "ac_bocor.jpg", "Sedang", "Diproses", "staff1, admin"),
            new PengajuanRow("PGJ-003", "Cek Ventilator", "Ventilator Model Z layar berkedip", "ICU - Lantai 2", "Alat Medis", "ventilator_icu.png", "Kritis", "Selesai", "admin")
        );
    }

    // private boolean canAccessPengajuan(PengajuanRow pengajuan) {
    //     if (canManage) {
    //         return true;
    //     }
    //     String currentUser = SidebarController.currentUsername == null
    //         ? "" : SidebarController.currentUsername.trim().toLowerCase();
    //     String akses = pengajuan.getAksesUser() == null
    //         ? "" : pengajuan.getAksesUser().toLowerCase();

    //     for (String u : akses.split(",")) {
    //         if (u.trim().equals(currentUser) && !currentUser.isEmpty()) {
    //             return true;
    //         }
    //     }
    //     return false;
    // }

    private void setupFilter() {
        cbRuangan.getItems().add("Semua Ruangan");
        cbRuangan.getItems().addAll(listRuangan);
        cbRuangan.setValue("Semua Ruangan");

        cbAsset.getItems().add("Semua Aset");
        cbAsset.getItems().addAll(listAsset);
        cbAsset.setValue("Semua Aset");

        cbUrgensi.getItems().add("Semua Urgensi");
        cbUrgensi.getItems().addAll(listUrgensi);
        cbUrgensi.setValue("Semua Urgensi");

        filteredData = new FilteredList<>(masterData, p -> true);
        tblKelolaPengajuan.setItems(filteredData);

        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbRuangan.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbAsset.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbUrgensi.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());

        useFilter();
    }

    private void useFilter() {
        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String ruangan = cbRuangan.getValue();
        String asset = cbAsset.getValue();
        String urgensi = cbUrgensi.getValue();

        filteredData.setPredicate(pengajuan -> {
            // if (!canAccessPengajuan(pengajuan)) {
            //     return false;
            // }
            boolean matchSearch = keyword.isEmpty()
                || pengajuan.getId().toLowerCase().contains(keyword)
                || pengajuan.getPengajuan().toLowerCase().contains(keyword)
                || pengajuan.getDeskripsi().toLowerCase().contains(keyword);
            boolean matchRuangan = ruangan == null || ruangan.equals("Semua Ruangan")
                || pengajuan.getRuangan().equals(ruangan);
            boolean matchAsset = asset == null || asset.equals("Semua Aset")
                || pengajuan.getAsset().equals(asset);
            boolean matchUrgensi = urgensi == null || urgensi.equals("Semua Urgensi")
                || pengajuan.getUrgensi().equals(urgensi);

            return matchSearch && matchRuangan && matchAsset && matchUrgensi;
        });
    }

    private void setupActionColumn() {
        colAksi.setCellFactory(param -> new TableCell<>() {
            // private final Button btnEdit = new Button("Edit");
            private final Button btnStatus = new Button("Proses");
            // private final HBox container = new HBox(6, btnEdit, btnStatus);
             private final HBox container = new HBox(6, btnStatus);

            {
                container.setAlignment(Pos.CENTER);
                // btnEdit.setStyle(
                //     "-fx-background-color: #0e7490; -fx-text-fill: white; " +
                //     "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                // );

                // btnEdit.setOnAction(event -> {
                //     PengajuanRow row = getTableView().getItems().get(getIndex());
                //     openFormPengajuan(row);
                // });

                btnStatus.setOnAction(event -> {
                    PengajuanRow row = getTableView().getItems().get(getIndex());
                    if ("Menunggu".equalsIgnoreCase(row.getStatus())) {
                        row.setStatus("Diproses");
                    } else if ("Diproses".equalsIgnoreCase(row.getStatus())) {
                        row.setStatus("Selesai");
                    } else {
                        row.setStatus("Menunggu");
                    }
                    tblKelolaPengajuan.refresh();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    PengajuanRow row = getTableView().getItems().get(getIndex());
                    if ("Menunggu".equalsIgnoreCase(row.getStatus())) {
                        btnStatus.setText("Proses");
                        btnStatus.setStyle(
                            "-fx-background-color: #d97706; -fx-text-fill: white; " +
                            "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                        );
                    } else if ("Diproses".equalsIgnoreCase(row.getStatus())) {
                        btnStatus.setText("Selesaikan");
                        btnStatus.setStyle(
                            "-fx-background-color: #16a34a; -fx-text-fill: white; " +
                            "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                        );
                    } else {
                        btnStatus.setText("Reset");
                        btnStatus.setStyle(
                            "-fx-background-color: #64748b; -fx-text-fill: white; " +
                            "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                        );
                    }
                    setGraphic(container);
                }
            }
        });
    }

    @FXML
    void handleAddAsset(ActionEvent event) {
        openFormPengajuan(null);
    }

    private void openFormPengajuan(PengajuanRow existing) {
        boolean isEdit = existing != null;

        Dialog<PengajuanRow> dialog = new Dialog<>();
        dialog.setTitle(isEdit ? "Edit Pengajuan Perawatan" : "Buat Pengajuan Perawatan Baru");
        dialog.setHeaderText(isEdit ? "Perbarui pengajuan " + existing.getId() : "Isi detail permasalahan aset atau ruangan");

        ButtonType btnSimpanType = new ButtonType(isEdit ? "Simpan" : "Kirim Pengajuan", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnSimpanType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 10, 20));

        TextField tfId = new TextField(isEdit ? existing.getId() : generateNextId());
        tfId.setDisable(true);

        TextField tfJudul = new TextField(isEdit ? existing.getPengajuan() : "");
        tfJudul.setPromptText("Contoh: AC Ruang Operasi Bocor");

        TextArea taDeskripsi = new TextArea(isEdit ? existing.getDeskripsi() : "");
        taDeskripsi.setPromptText("Jelaskan kronologi atau detail permasalahan...");
        taDeskripsi.setPrefRowCount(3);
        taDeskripsi.setWrapText(true);

        ComboBox<String> formRuangan = new ComboBox<>(listRuangan);
        ComboBox<String> formAsset = new ComboBox<>(listAsset);
        ComboBox<String> formUrgensi = new ComboBox<>(listUrgensi);
        ComboBox<String> formStatus = new ComboBox<>(listStatus);

        formRuangan.setValue(isEdit ? existing.getRuangan() : listRuangan.get(0));
        formAsset.setValue(isEdit ? existing.getAsset() : listAsset.get(0));
        formUrgensi.setValue(isEdit ? existing.getUrgensi() : listUrgensi.get(1));
        formStatus.setValue(isEdit ? existing.getStatus() : "Menunggu");

        TextField tfDokumentasi = new TextField(isEdit ? existing.getDokumentasi() : "");
        tfDokumentasi.setPromptText("Belum ada file dipilih");
        tfDokumentasi.setEditable(false);

        Button btnPilihFile = new Button("Pilih File");
        btnPilihFile.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Pilih Dokumentasi Permasalahan");
            fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Gambar / Dokumen", "*.png", "*.jpg", "*.jpeg", "*.pdf")
            );
            File selectedFile = fileChooser.showOpenDialog(dialog.getDialogPane().getScene().getWindow());
            if (selectedFile != null) {
                tfDokumentasi.setText(selectedFile.getName());
            }
        });

        HBox dokBox = new HBox(8, tfDokumentasi, btnPilihFile);
        dokBox.setAlignment(Pos.CENTER_LEFT);

        int r = 0;
        grid.addRow(r++, new Label("ID Pengajuan:"), tfId);
        grid.addRow(r++, new Label("Judul Pengajuan:"), tfJudul);
        grid.addRow(r++, new Label("Ruangan:"), formRuangan);
        grid.addRow(r++, new Label("Aset:"), formAsset);
        grid.addRow(r++, new Label("Urgensi:"), formUrgensi);
        grid.addRow(r++, new Label("Deskripsi Masalah:"), taDeskripsi);
        grid.addRow(r++, new Label("Dokumentasi:"), dokBox);
        if (isEdit && canManage) {
            grid.addRow(r++, new Label("Status:"), formStatus);
        }

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(btn -> {
            if (btn == btnSimpanType) {
                if (tfJudul.getText().trim().isEmpty() || taDeskripsi.getText().trim().isEmpty()) {
                    Alert alert = new Alert(Alert.AlertType.WARNING, "Judul dan deskripsi permasalahan tidak boleh kosong!");
                    alert.showAndWait();
                    return null;
                }
                String docValue = tfDokumentasi.getText().trim().isEmpty()
                    ? "-" : tfDokumentasi.getText().trim();
                String pengaju = isEdit ? existing.getAksesUser()
                    : (SidebarController.currentUsername == null ? "user" : SidebarController.currentUsername);

                return new PengajuanRow(
                    tfId.getText().trim(),
                    tfJudul.getText().trim(),
                    taDeskripsi.getText().trim(),
                    formRuangan.getValue(),
                    formAsset.getValue(),
                    docValue,
                    formUrgensi.getValue(),
                    isEdit ? formStatus.getValue() : "Menunggu",
                    pengaju
                );
            }
            return null;
        });

        Optional<PengajuanRow> hasil = dialog.showAndWait();
        hasil.ifPresent(row -> {
            if (isEdit) {
                existing.setPengajuan(row.getPengajuan());
                existing.setDeskripsi(row.getDeskripsi());
                existing.setRuangan(row.getRuangan());
                existing.setAsset(row.getAsset());
                existing.setDokumentasi(row.getDokumentasi());
                existing.setUrgensi(row.getUrgensi());
                existing.setStatus(row.getStatus());
                tblKelolaPengajuan.refresh();
            } else {
                masterData.add(row);
            }
        });
    }

    private String generateNextId() {
        return String.format("PGJ-%03d", masterData.size() + 1);
    }

    public static class PengajuanRow {
        private final String id;
        private String pengajuan;
        private String deskripsi;
        private String ruangan;
        private String asset;
        private String dokumentasi;
        private String urgensi;
        private String status;
        private String aksesUser;

        public PengajuanRow(String id, String pengajuan, String deskripsi, String ruangan,
                            String asset, String dokumentasi, String urgensi, String status, String aksesUser) {
            this.id = id;
            this.pengajuan = pengajuan;
            this.deskripsi = deskripsi;
            this.ruangan = ruangan;
            this.asset = asset;
            this.dokumentasi = dokumentasi;
            this.urgensi = urgensi;
            this.status = status;
            this.aksesUser = aksesUser;
        }

        public String getId() { return id; }
        public String getPengajuan() { return pengajuan; }
        public void setPengajuan(String pengajuan) { this.pengajuan = pengajuan; }
        public String getDeskripsi() { return deskripsi; }
        public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
        public String getRuangan() { return ruangan; }
        public void setRuangan(String ruangan) { this.ruangan = ruangan; }
        public String getAsset() { return asset; }
        public void setAsset(String asset) { this.asset = asset; }
        public String getDokumentasi() { return dokumentasi; }
        public void setDokumentasi(String dokumentasi) { this.dokumentasi = dokumentasi; }
        public String getUrgensi() { return urgensi; }
        public void setUrgensi(String urgensi) { this.urgensi = urgensi; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getAksesUser() { return aksesUser; }
        public void setAksesUser(String aksesUser) { this.aksesUser = aksesUser; }
    }
}
