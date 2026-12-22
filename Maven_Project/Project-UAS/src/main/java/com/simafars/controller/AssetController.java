package com.simafars.controller;

import java.util.Optional;

import com.simafars.controller.RuanganController.RuanganRow;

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
public class AssetController {

    @FXML private Button btnAddAsset;
    @FXML private ComboBox<String> cbKategori;
    @FXML private ComboBox<String> cbKondisi;
    @FXML private ComboBox<String> cbRuangan;

    @FXML private TableColumn<AssetRow, Void> colAksi;
    @FXML private TableColumn<AssetRow, String> colId;
    @FXML private TableColumn<AssetRow, String> colKategori;
    @FXML private TableColumn<AssetRow, String> colKondisi;
    @FXML private TableColumn<AssetRow, String> colKritikalitas;
    @FXML private TableColumn<AssetRow, String> colNamaAsset;
    @FXML private TableColumn<AssetRow, String> colRuangan;
    @FXML private TableColumn<AssetRow, String> colStatus;

    @FXML private Label lblTitle;
    @FXML private Label lblUserInfo;
    @FXML private TableView<AssetRow> tblAsset;
    @FXML private TextField txtSearch;

    private final ObservableList<AssetRow> masterData = FXCollections.observableArrayList();
    private FilteredList<AssetRow> filteredData;

    private final ObservableList<String> listRuangan = FXCollections.observableArrayList(
        "ICU - Lantai 2", "UGD - Bed 3", "Ruang Operasi 1", "Ruang Sterilisasi", "Ruang Utilitas MEP"
    );
    private final ObservableList<String> listKategori = FXCollections.observableArrayList(
        "Alat Medis", "Fasilitas HVAC", "Alat Sterilisasi", "MEP / Utilitas"
    );
    private final ObservableList<String> listKondisi = FXCollections.observableArrayList(
        "Baik", "Rusak Ringan", "Rusak Berat", "Perlu Kalibrasi"
    );
    private final ObservableList<String> listKritikalitas = FXCollections.observableArrayList(
        "Rendah", "Sedang", "Tinggi", "Kritis"
    );

    @FXML
    public void initialize() {
        lblUserInfo.setText(SidebarController.currentUsername + " - " + SidebarController.currentRole);

        boolean isAdmin = "Administrator".equals(SidebarController.currentRole);
        btnAddAsset.setVisible(isAdmin);
        btnAddAsset.setManaged(isAdmin);
        colAksi.setVisible(isAdmin);

        setupColumn();
        loadData();
        setupFilter();
        setupRowClick();

        if (isAdmin) {
            setupActionColumn();
        }
    }

    private void setupColumn() {
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));
        colNamaAsset.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNamaAsset()));
        colKategori.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKategori()));
        colRuangan.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRuangan()));
        colKondisi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKondisi()));
        colKritikalitas.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKritikalitas()));
        colStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
    }


    private void setupRowClick() {
    tblAsset.setRowFactory(tv -> {
        TableRow<AssetRow> row = new TableRow<>();
        row.setOnMouseClicked(event -> {
            if (!row.isEmpty() && event.getClickCount() == 2) {
                showDetailModal(row.getItem());
            }
        });
        return row;
    });
}
    private void showDetailModal(AssetRow asset) {
    Dialog<Void> dialog = new Dialog<>();
    dialog.setTitle("Detail Asset - " + asset.getId());
    dialog.setHeaderText(asset.getNamaAsset());
    dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

    GridPane grid = new GridPane();
    grid.setHgap(16);
    grid.setVgap(10);
    grid.setPadding(new Insets(20, 24, 12, 24));

    int rowIndex = 0;
    grid.addRow(rowIndex++, new Label("ID Asset:"), new Label(asset.getId()));
    grid.addRow(rowIndex++, new Label("Nama Asset:"), new Label(asset.getNamaAsset()));
    grid.addRow(rowIndex++, new Label("Kategori:"), new Label(asset.getKategori()));
    grid.addRow(rowIndex++, new Label("Ruangan:"), new Label(asset.getRuangan()));
    grid.addRow(rowIndex++, new Label("Kondisi:"), new Label(asset.getKondisi()));
     grid.addRow(rowIndex++, new Label("Kritikalitas:"), new Label(asset.getKritikalitas()));
    grid.addRow(rowIndex++, new Label("Status:"), new Label(asset.getStatus()));
    dialog.getDialogPane().setContent(grid);
    dialog.showAndWait();
}

    private void loadData() {
        masterData.addAll(
            new AssetRow("AST-001", "Ventilator Philips V60", "Alat Medis", "ICU - Lantai 2", "Baik", "Kritis", "Aktif"),
            new AssetRow("AST-002", "Defibrillator Zoll R", "Alat Medis", "UGD - Bed 3", "Baik", "Tinggi", "Aktif"),
            new AssetRow("AST-003", "AC Central Daikin 5 PK", "Fasilitas HVAC", "Ruang Operasi 1", "Rusak Ringan", "Sedang", "Aktif"),
            new AssetRow("AST-004", "Autoclave Tuttnauer", "Alat Sterilisasi", "Ruang Sterilisasi", "Perlu Kalibrasi", "Tinggi", "Aktif"),
            new AssetRow("AST-005", "Generator Darurat 250kVA", "MEP / Utilitas", "Ruang Utilitas MEP", "Baik", "Kritis", "Nonaktif")
        );
    }

    private void setupFilter() {
        cbRuangan.getItems().add("Semua Ruangan");
        cbRuangan.getItems().addAll(listRuangan);
        cbRuangan.setValue("Semua Ruangan");

        cbKondisi.getItems().add("Semua Kondisi");
        cbKondisi.getItems().addAll(listKondisi);
        cbKondisi.setValue("Semua Kondisi");

        cbKategori.getItems().add("Semua Kategori");
        cbKategori.getItems().addAll(listKategori);
        cbKategori.setValue("Semua Kategori");

        filteredData = new FilteredList<>(masterData, p -> true);
        tblAsset.setItems(filteredData);

        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbRuangan.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbKondisi.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbKategori.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());
    }

    private void useFilter() {
        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String ruangan = cbRuangan.getValue();
        String kondisi = cbKondisi.getValue();
        String kategori = cbKategori.getValue();

        filteredData.setPredicate(asset -> {
            boolean matchSearch = keyword.isEmpty()
                || asset.getId().toLowerCase().contains(keyword)
                || asset.getNamaAsset().toLowerCase().contains(keyword);
            boolean matchRuangan = ruangan == null || ruangan.equals("Semua Ruangan")
                || asset.getRuangan().equals(ruangan);
            boolean matchKondisi = kondisi == null || kondisi.equals("Semua Kondisi")
                || asset.getKondisi().equals(kondisi);
            boolean matchKategori = kategori == null || kategori.equals("Semua Kategori")
                || asset.getKategori().equals(kategori);

            return matchSearch && matchRuangan && matchKondisi && matchKategori;
        });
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
                    AssetRow row = getTableView().getItems().get(getIndex());
                    openFormAsset(row);
                });

                btnToggle.setOnAction(event -> {
                    AssetRow row = getTableView().getItems().get(getIndex());
                    boolean sedangAktif = "Aktif".equalsIgnoreCase(row.getStatus());
                    row.setStatus(sedangAktif ? "Nonaktif" : "Aktif");
                    tblAsset.refresh();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    AssetRow row = getTableView().getItems().get(getIndex());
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
    void handleAddAsset(ActionEvent event) {
        openFormAsset(null);
    }

    private void openFormAsset(AssetRow existing) {
        boolean isEdit = existing != null;

        Dialog<AssetRow> dialog = new Dialog<>();
        dialog.setTitle(isEdit ? "Edit Data Asset" : "Tambah Asset Baru");
        dialog.setHeaderText(isEdit ? "Perbarui informasi asset " + existing.getId() : "Masukkan detail asset baru");

        ButtonType btnSimpanType = new ButtonType("Simpan", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnSimpanType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 10, 20));

        TextField tfId = new TextField(isEdit ? existing.getId() : generateNextId());
        tfId.setDisable(isEdit);
        TextField tfNama = new TextField(isEdit ? existing.getNamaAsset() : "");
        ComboBox<String> formKategori = new ComboBox<>(listKategori);
        ComboBox<String> formRuangan = new ComboBox<>(listRuangan);
        ComboBox<String> formKondisi = new ComboBox<>(listKondisi);
        ComboBox<String> formKritikalitas = new ComboBox<>(listKritikalitas);

        formKategori.setValue(isEdit ? existing.getKategori() : listKategori.get(0));
        formRuangan.setValue(isEdit ? existing.getRuangan() : listRuangan.get(0));
        formKondisi.setValue(isEdit ? existing.getKondisi() : listKondisi.get(0));
        formKritikalitas.setValue(isEdit ? existing.getKritikalitas() : listKritikalitas.get(1));

        grid.addRow(0, new Label("ID Asset:"), tfId);
        grid.addRow(1, new Label("Nama Asset:"), tfNama);
        grid.addRow(2, new Label("Kategori:"), formKategori);
        grid.addRow(3, new Label("Ruangan:"), formRuangan);
        grid.addRow(4, new Label("Kondisi:"), formKondisi);
        grid.addRow(5, new Label("Kritikalitas:"), formKritikalitas);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(btn -> {
            if (btn == btnSimpanType) {
                if (tfNama.getText().trim().isEmpty()) {
                    Alert alert = new Alert(Alert.AlertType.WARNING, "Nama asset tidak boleh kosong!");
                    alert.showAndWait();
                    return null;
                }
                return new AssetRow(
                    tfId.getText().trim(),
                    tfNama.getText().trim(),
                    formKategori.getValue(),
                    formRuangan.getValue(),
                    formKondisi.getValue(),
                    formKritikalitas.getValue(),
                    isEdit ? existing.getStatus() : "Aktif"
                );
            }
            return null;
        });

        Optional<AssetRow> hasil = dialog.showAndWait();
        hasil.ifPresent(row -> {
            if (isEdit) {
                existing.setNamaAsset(row.getNamaAsset());
                existing.setKategori(row.getKategori());
                existing.setRuangan(row.getRuangan());
                existing.setKondisi(row.getKondisi());
                existing.setKritikalitas(row.getKritikalitas());
                tblAsset.refresh();
            } else {
                masterData.add(row);
            }
        });
    }

    private String generateNextId() {
        return String.format("AST-%03d", masterData.size() + 1);
    }

    public static class AssetRow {
        private final String id;
        private String namaAsset;
        private String kategori;
        private String ruangan;
        private String kondisi;
        private String kritikalitas;
        private String status;

        public AssetRow(String id, String namaAsset, String kategori, String ruangan,
                        String kondisi, String kritikalitas, String status) {
            this.id = id;
            this.namaAsset = namaAsset;
            this.kategori = kategori;
            this.ruangan = ruangan;
            this.kondisi = kondisi;
            this.kritikalitas = kritikalitas;
            this.status = status;
        }

        public String getId() { return id; }
        public String getNamaAsset() { return namaAsset; }
        public void setNamaAsset(String namaAsset) { this.namaAsset = namaAsset; }
        public String getKategori() { return kategori; }
        public void setKategori(String kategori) { this.kategori = kategori; }
        public String getRuangan() { return ruangan; }
        public void setRuangan(String ruangan) { this.ruangan = ruangan; }
        public String getKondisi() { return kondisi; }
        public void setKondisi(String kondisi) { this.kondisi = kondisi; }
        public String getKritikalitas() { return kritikalitas; }
        public void setKritikalitas(String kritikalitas) { this.kritikalitas = kritikalitas; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}
