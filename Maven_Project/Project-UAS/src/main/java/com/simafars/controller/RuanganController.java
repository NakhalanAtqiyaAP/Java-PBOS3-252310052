package com.simafars.controller;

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
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.TableRow;

public class RuanganController {

    @FXML private Button btnAddRuangan;
    @FXML private ComboBox<String> cbLokasi;
    @FXML private ComboBox<String> cbStatus;

    @FXML private TableColumn<RuanganRow, Void> colAksi;
    @FXML private TableColumn<RuanganRow, String> colId;
    @FXML private TableColumn<RuanganRow, String> colNamaRuangan;
    @FXML private TableColumn<RuanganRow, String> colLokasi;
    @FXML private TableColumn<RuanganRow, String> colFungsi;
    @FXML private TableColumn<RuanganRow, String> colAsset;
    @FXML private TableColumn<RuanganRow, String> colAksesUser;
    @FXML private TableColumn<RuanganRow, String> colStatus;

    @FXML private Label lblTitle;
    @FXML private Label lblUserInfo;
    @FXML private TableView<RuanganRow> tblRuangan;
    @FXML private TextField txtSearch;

    private final ObservableList<RuanganRow> masterData = FXCollections.observableArrayList();
    private FilteredList<RuanganRow> filteredData;
    private boolean canManage;

    private final ObservableList<String> listLokasi = FXCollections.observableArrayList(
        "ICU - Lantai 2", "UGD - Bed 3", "Ruang Operasi 1", "Ruang Sterilisasi", "Ruang Utilitas MEP"
    );
    private final ObservableList<String> listStatus = FXCollections.observableArrayList(
        "Aktif", "Nonaktif"
    );

    @FXML
    public void initialize() {
        String role = SidebarController.currentRole;
        canManage = "Administrator".equals(role) || "Teknisi".equals(role);

        lblUserInfo.setText(SidebarController.currentUsername + " - " + SidebarController.currentRole);

        btnAddRuangan.setVisible(canManage);
        btnAddRuangan.setManaged(canManage);
        colAksi.setVisible(canManage);
        colAksesUser.setVisible(canManage);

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
        colNamaRuangan.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNamaRuangan()));
        colLokasi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLokasi()));
        colAsset.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAsset()));
        colFungsi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFungsi()));
        colAksesUser.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAksesUser()));
        colStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
    }

    private void setupRowClick() {
    tblRuangan.setRowFactory(tv -> {
        TableRow<RuanganRow> row = new TableRow<>();
        row.setOnMouseClicked(event -> {
            if (!row.isEmpty() && event.getClickCount() == 2) {
                showDetailModal(row.getItem());
            }
        });
        return row;
    });
}

    private void loadData() {
        masterData.addAll(
            new RuanganRow("R-001", "Ruang Operasi 1", "Ruang Operasi 1", "Operasi Bedah",
                "AC Central Daikin 5 PK", "stafrs, manajemen", "Aktif"),
            new RuanganRow("R-002", "ICU - Lantai 2", "ICU - Lantai 2", "Perawatan Intensif",
                "Ventilator Philips V60", "stafrs, manajemen", "Aktif"),
            new RuanganRow("R-003", "UGD - Bed 3", "UGD - Bed 3", "Gawat Darurat",
                "Defibrillator Zoll R", "stafrs, manajemen", "Nonaktif"),
            new RuanganRow("R-004", "Ruang Sterilisasi", "Ruang Sterilisasi", "Sterilisasi Alat Medis",
                "Autoclave Tuttnauer", "stafrs, manajemen", "Aktif"),
            new RuanganRow("R-005", "Ruang Utilitas MEP", "Ruang Utilitas MEP", "Pemeliharaan Mekanikal dan Elektrikal",
                "Generator Darurat 250kVA", "stafrs, manajemen", "Aktif")
        );
    }

    private boolean canAcsessRuangan(RuanganRow ruangan) {
        if (canManage) {
            return true;
        }
        String currentUser = SidebarController.currentUsername == null
            ? "" : SidebarController.currentUsername.trim().toLowerCase();
        String akses = ruangan.getAksesUser() == null
            ? "" : ruangan.getAksesUser().toLowerCase();

        for (String u : akses.split(",")) {
            if (u.trim().equals(currentUser) && !currentUser.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private void setupFilter() {
        cbStatus.getItems().add("Semua Status");
        cbStatus.getItems().addAll(listStatus);
        cbStatus.setValue("Semua Status");

        cbLokasi.getItems().add("Semua Lokasi");
        cbLokasi.getItems().addAll(listLokasi);
        cbLokasi.setValue("Semua Lokasi");

        filteredData = new FilteredList<>(masterData, p -> true);
        tblRuangan.setItems(filteredData);

        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbStatus.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbLokasi.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());

        useFilter();
    }

    private void useFilter() {
        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String status = cbStatus.getValue();
        String lokasi = cbLokasi.getValue();

        filteredData.setPredicate(ruangan -> {
            if (!canAcsessRuangan(ruangan)) {
                return false;
            }
            boolean matchSearch = keyword.isEmpty()
                || ruangan.getId().toLowerCase().contains(keyword)
                || ruangan.getNamaRuangan().toLowerCase().contains(keyword)
                || ruangan.getAsset().toLowerCase().contains(keyword);
            boolean matchStatus = status == null || status.equals("Semua Status")
                || ruangan.getStatus().equals(status);
            boolean matchLokasi = lokasi == null || lokasi.equals("Semua Lokasi")
                || ruangan.getLokasi().equals(lokasi);

            return matchSearch && matchStatus && matchLokasi;
        });
    }
     private void showDetailModal(RuanganRow ruangan) {
    Dialog<Void> dialog = new Dialog<>();
    dialog.setTitle("Detail Ruangan - " + ruangan.getId());
    dialog.setHeaderText(ruangan.getNamaRuangan());
    dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

    GridPane grid = new GridPane();
    grid.setHgap(16);
    grid.setVgap(10);
    grid.setPadding(new Insets(20, 24, 12, 24));

    int rowIndex = 0;
    grid.addRow(rowIndex++, new Label("ID Ruangan:"), new Label(ruangan.getId()));
    grid.addRow(rowIndex++, new Label("Nama Ruangan:"), new Label(ruangan.getNamaRuangan()));
    grid.addRow(rowIndex++, new Label("Lokasi:"), new Label(ruangan.getLokasi()));
    grid.addRow(rowIndex++, new Label("Fungsi:"), new Label(ruangan.getFungsi()));

    Label lblAsset = new Label(ruangan.getAsset());
    lblAsset.setWrapText(true);
    lblAsset.setMaxWidth(280);
    grid.addRow(rowIndex++, new Label("Asset Terhubung:"), lblAsset);

    if (canManage) {
        grid.addRow(rowIndex++, new Label("Diarahkan Ke:"), new Label(ruangan.getAksesUser()));
    }

    grid.addRow(rowIndex++, new Label("Status:"), new Label(ruangan.getStatus()));

    dialog.getDialogPane().setContent(grid);
    dialog.showAndWait();
}
    private void setupActionColumn() {
        colAksi.setCellFactory(param -> new TableCell<>() {
            private final Button btnEdit = new Button("Edit");
            private final Button btnToggle = new Button();
            private final HBox container = new HBox(6, btnEdit, btnToggle);

            {
                container.setAlignment(Pos.CENTER);
                btnEdit.setStyle(
                    "-fx-background-color: #0e7490; -fx-text-fill: white; " +
                    "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                );

                btnEdit.setOnAction(event -> {
                    RuanganRow row = getTableView().getItems().get(getIndex());
                    openFormRuangan(row);
                });

                btnToggle.setOnAction(event -> {
                    RuanganRow row = getTableView().getItems().get(getIndex());
                    boolean sedangAktif = "Aktif".equalsIgnoreCase(row.getStatus());
                    row.setStatus(sedangAktif ? "Nonaktif" : "Aktif");
                    tblRuangan.refresh();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    RuanganRow row = getTableView().getItems().get(getIndex());
                    if ("Aktif".equalsIgnoreCase(row.getStatus())) {
                        btnToggle.setText("Nonaktifkan");
                        btnToggle.setStyle(
                            "-fx-background-color: #ef4444; -fx-text-fill: white; " +
                            "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                        );
                    } else {
                        btnToggle.setText("Aktifkan");
                        btnToggle.setStyle(
                            "-fx-background-color: #16a34a; -fx-text-fill: white; " +
                            "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                        );
                    }
                    setGraphic(container);
                }
            }
        });
    }

    @FXML
    void handleAddRuangan(ActionEvent event) {
        openFormRuangan(null);
    }

    private void openFormRuangan(RuanganRow existing) {
        boolean isEdit = existing != null;

        Dialog<RuanganRow> dialog = new Dialog<>();
        dialog.setTitle(isEdit ? "Edit Data Ruangan" : "Tambah Ruangan Baru");
        dialog.setHeaderText(isEdit ? "Perbarui informasi Ruangan " + existing.getId() : "Masukkan detail Ruangan baru");

        ButtonType btnSimpanType = new ButtonType("Simpan", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnSimpanType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 10, 20));

        TextField tfId = new TextField(isEdit ? existing.getId() : generateNextId());
        tfId.setDisable(true);
        TextField tfNama = new TextField(isEdit ? existing.getNamaRuangan() : "");
        ComboBox<String> formLokasi = new ComboBox<>(listLokasi);
        formLokasi.setValue(isEdit ? existing.getLokasi() : listLokasi.get(0));
        TextField tfFungsi = new TextField(isEdit ? existing.getFungsi() : "");
        TextField tfAsset = new TextField(isEdit ? existing.getAsset() : "");
        tfAsset.setPromptText("Contoh: Ventilator Philips V60, Monitor Pasien");
        TextField tfAkses = new TextField(isEdit ? existing.getAksesUser() : "");
        tfAkses.setPromptText("Contoh: stafrs, manajemen");

        grid.addRow(0, new Label("ID Ruangan:"), tfId);
        grid.addRow(1, new Label("Nama Ruangan:"), tfNama);
        grid.addRow(2, new Label("Lokasi:"), formLokasi);
        grid.addRow(3, new Label("Fungsi Ruangan:"), tfFungsi);
        grid.addRow(4, new Label("Asset:"), tfAsset);
        grid.addRow(5, new Label("Diarahkan Ke:"), tfAkses);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(btn -> {
            if (btn == btnSimpanType) {
                if (tfNama.getText().trim().isEmpty()) {
                    Alert alert = new Alert(Alert.AlertType.WARNING, "Nama Ruangan tidak boleh kosong!");
                    alert.showAndWait();
                    return null;
                }
                String assetText = tfAsset.getText().trim();
                return new RuanganRow(
                    tfId.getText().trim(),
                    tfNama.getText().trim(),
                    formLokasi.getValue(),
                    tfFungsi.getText().trim(),
                    assetText.isEmpty() ? "-" : assetText,
                    tfAkses.getText().trim(),
                    isEdit ? existing.getStatus() : "Aktif"
                );
            }
            return null;
        });

        Optional<RuanganRow> hasil = dialog.showAndWait();
        hasil.ifPresent(row -> {
            if (isEdit) {
                existing.setNamaRuangan(row.getNamaRuangan());
                existing.setLokasi(row.getLokasi());
                existing.setFungsi(row.getFungsi());
                existing.setAsset(row.getAsset());
                existing.setAksesUser(row.getAksesUser());
                tblRuangan.refresh();
            } else {
                masterData.add(row);
            }
        });
    }

    private String generateNextId() {
        return String.format("R-%03d", masterData.size() + 1);
    }

    public static class RuanganRow {
        private final String id;
        private String namaRuangan;
        private String lokasi;
        private String fungsi;
        private String asset;
        private String aksesUser;
        private String status;

        public RuanganRow(String id, String namaRuangan, String lokasi, String fungsi,
                          String asset, String aksesUser, String status) {
            this.id = id;
            this.namaRuangan = namaRuangan;
            this.lokasi = lokasi;
            this.fungsi = fungsi;
            this.asset = asset;
            this.aksesUser = aksesUser;
            this.status = status;
        }

        public String getId() { return id; }
        public String getNamaRuangan() { return namaRuangan; }
        public void setNamaRuangan(String namaRuangan) { this.namaRuangan = namaRuangan; }
        public String getLokasi() { return lokasi; }
        public void setLokasi(String lokasi) { this.lokasi = lokasi; }
        public String getFungsi() { return fungsi; }
        public void setFungsi(String fungsi) { this.fungsi = fungsi; }
        public String getAsset() { return asset; }
        public void setAsset(String asset) { this.asset = asset; }
        public String getAksesUser() { return aksesUser; }
        public void setAksesUser(String aksesUser) { this.aksesUser = aksesUser; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}
