package com.simafars.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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
import javafx.stage.Modality;

public class KelolaPengajuanController {

    @FXML private ComboBox<String> cbUrgensi;
    @FXML private ComboBox<String> cbAsset;
    @FXML private ComboBox<String> cbRuangan;

    @FXML private TableColumn<KelolaPengajuanRow, Void> colAksi;
    @FXML private TableColumn<KelolaPengajuanRow, String> colId;
    @FXML private TableColumn<KelolaPengajuanRow, String> colPengajuan;
    @FXML private TableColumn<KelolaPengajuanRow, String> colDeskripsi;
    @FXML private TableColumn<KelolaPengajuanRow, String> colAsset;
    @FXML private TableColumn<KelolaPengajuanRow, String> colDokumentasi;
    @FXML private TableColumn<KelolaPengajuanRow, String> colRuangan;
    @FXML private TableColumn<KelolaPengajuanRow, String> colUrgensi;
    @FXML private TableColumn<KelolaPengajuanRow, String> colStatus;
    @FXML private TableColumn<KelolaPengajuanRow, String> colUser;

    @FXML private Label lblTitle;
    @FXML private Label lblUserInfo;
    @FXML private TableView<KelolaPengajuanRow> tblKelolaPengajuan;
    @FXML private TextField txtSearch;

    private final ObservableList<KelolaPengajuanRow> masterData = FXCollections.observableArrayList();
    private FilteredList<KelolaPengajuanRow> filteredData;
    private boolean canManage;

    private static final DateTimeFormatter LOG_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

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
        canManage = "Administrator".equalsIgnoreCase(role) || "Staffrs".equalsIgnoreCase(role)
            || "Teknisi".equalsIgnoreCase(role);

        lblUserInfo.setText(SidebarController.currentUsername + " - " + SidebarController.currentRole);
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
            TableRow<KelolaPengajuanRow> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 2) {
                    showDetailModal(row.getItem());
                }
            });
            return row;
        });
    }

    private void showDetailModal(KelolaPengajuanRow pengajuan) {
        Dialog<Void> dialog = new Dialog<>();


        dialog.setTitle("Detail Pengajuan - " + pengajuan.getId());
        dialog.setHeaderText(pengajuan.getPengajuan());
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 24, 12, 24));

        int r = 0;
        grid.addRow(r++, new Label("ID Pengajuan:"), new Label(pengajuan.getId()));
        grid.addRow(r++, new Label("Judul Pengajuan:"), new Label(pengajuan.getPengajuan()));

        Label lblDeskripsi = new Label(pengajuan.getDeskripsi());
        lblDeskripsi.setWrapText(true);
        lblDeskripsi.setMaxWidth(340);
        grid.addRow(r++, new Label("Deskripsi Masalah:"), lblDeskripsi);

        grid.addRow(r++, new Label("Ruangan:"), new Label(pengajuan.getRuangan()));
        grid.addRow(r++, new Label("Aset:"), new Label(pengajuan.getAsset()));
        grid.addRow(r++, new Label("Dokumentasi:"), new Label(pengajuan.getDokumentasi()));
        grid.addRow(r++, new Label("Urgensi:"), new Label(pengajuan.getUrgensi()));
        grid.addRow(r++, new Label("Status:"), new Label(pengajuan.getStatus()));
        grid.addRow(r++, new Label("Pengaju / Akses:"), new Label(pengajuan.getAksesUser()));

        TextArea taHasil = new TextArea(pengajuan.getHasilPemeriksaan());
        taHasil.setEditable(false);
        taHasil.setWrapText(true);
        taHasil.setPrefRowCount(2);
        taHasil.setPrefWidth(340);
        grid.addRow(r++, new Label("Hasil Pemeriksaan:"), taHasil);

        TextArea taTindakan = new TextArea(pengajuan.getTindakanPemeliharaan());
        taTindakan.setEditable(false);
        taTindakan.setWrapText(true);
        taTindakan.setPrefRowCount(2);
        taTindakan.setPrefWidth(340);
        grid.addRow(r++, new Label("Tindakan Pemeliharaan:"), taTindakan);

        TextArea taRiwayat = new TextArea(pengajuan.getRiwayatText());
        taRiwayat.setEditable(false);
        taRiwayat.setWrapText(true);
        taRiwayat.setPrefRowCount(4);
        taRiwayat.setPrefWidth(340);
        grid.addRow(r++, new Label("Riwayat Pemeliharaan:"), taRiwayat);

        dialog.getDialogPane().setContent(grid);
        dialog.showAndWait();
    }

    private void loadData() {
        KelolaPengajuanRow p1 = new KelolaPengajuanRow(
            "PGJ-001", "Perbaikan Sterilizer", "Sterilizer Model X tidak mencapai suhu optimal",
            "Ruang Sterilisasi", "Alat Sterilisasi", "sterilizer_error.jpg", "Tinggi", "Menunggu", "admin",
            "-", "-"
        );
        p1.addRiwayat("27-12-2026 08:30 | admin | Pengajuan dibuat (Status: Menunggu)");

        KelolaPengajuanRow p2 = new KelolaPengajuanRow(
            "PGJ-002", "Servis AC Ruang Operasi", "AC Unit Model Y bocor air ke lantai",
            "Ruang Operasi 1", "Fasilitas HVAC", "ac_bocor.jpg", "Sedang", "Diproses", "staff1, admin",
            "Saluran pembuangan kondensat tersumbat lumut.", "Sedang dilakukan pembersihan pipa drainase."
        );
        p2.addRiwayat("26-12-2026 10:15 | staff1 | Pengajuan dibuat (Status: Menunggu)");
        p2.addRiwayat("26-12-2026 13:00 | teknisi | Status diubah ke Diproses, pemeriksaan awal dicatat.");

        KelolaPengajuanRow p3 = new KelolaPengajuanRow(
            "PGJ-003", "Cek Ventilator", "Ventilator Model Z layar berkedip",
            "ICU - Lantai 2", "Alat Medis", "ventilator_icu.png", "Kritis", "Selesai", "admin",
            "Konektor daya internal longgar.", "Kabel daya diganti dan unit lolos uji kalibrasi."
        );
        p3.addRiwayat("25-12-2026 09:00 | admin | Pengajuan dibuat (Status: Menunggu)");
        p3.addRiwayat("25-12-2026 11:20 | teknisi | Perbaikan selesai dan status diubah ke Selesai.");

        masterData.addAll(p1, p2, p3);
    }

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
            private final ComboBox<String> cbStatusAksi = new ComboBox<>(listStatus);
            private final Button btnCatat = new Button("Catat");
            private final HBox container = new HBox(6, cbStatusAksi, btnCatat);
            private boolean isUpdating = false;

            {
                container.setAlignment(Pos.CENTER);
                cbStatusAksi.setPrefWidth(100);

                btnCatat.setStyle(
                    "-fx-background-color: #0e7490; -fx-text-fill: white; " +
                    "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                );

                cbStatusAksi.valueProperty().addListener((obs, oldVal, newVal) -> {
                    if (isUpdating || newVal == null || newVal.equals(oldVal)) {
                        return;
                    }
                    int index = getIndex();
                    if (index >= 0 && index < getTableView().getItems().size()) {
                        KelolaPengajuanRow row = getTableView().getItems().get(index);
                        String statusLama = row.getStatus();
                        if (!newVal.equals(statusLama)) {
                            row.setStatus(newVal);
                            row.addRiwayat(formatLog("Status diubah: " + statusLama + " -> " + newVal));
                            applyStatusStyle(newVal);
                            tblKelolaPengajuan.refresh();
                        }
                    }
                });

                btnCatat.setOnAction(event -> {
                    KelolaPengajuanRow row = getTableView().getItems().get(getIndex());
                    openFormFollowUp(row);
                });
            }

            private void applyStatusStyle(String status) {
                String warna;
                if ("Diproses".equalsIgnoreCase(status)) {
                    warna = "#d97706";
                } else if ("Selesai".equalsIgnoreCase(status)) {
                    warna = "#16a34a";
                } else if ("Ditolak".equalsIgnoreCase(status)) {
                    warna = "#ef4444";
                } else {
                    warna = "#64748b";
                }
                cbStatusAksi.setStyle(
                    "-fx-background-color: " + warna + "; " +
                    "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px; " +
                    "-fx-mark-color: white;"
                );
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    KelolaPengajuanRow row = getTableView().getItems().get(getIndex());
                    isUpdating = true;
                    cbStatusAksi.setValue(row.getStatus());
                    applyStatusStyle(row.getStatus());
                    isUpdating = false;
                    setGraphic(container);
                }
            }
        });
    }

    private void openFormFollowUp(KelolaPengajuanRow row) {
        Dialog<ButtonType> dialog = new Dialog<>();

        // Fungsi mengidentifikasi modal sebagai modal window dari aplikasi utama
        dialog.initOwner(tblKelolaPengajuan.getScene().getWindow());
        dialog.initModality(Modality.WINDOW_MODAL);

        dialog.setTitle("Catat Pemeriksaan & Pemeliharaan - " + row.getId());
        dialog.setHeaderText(row.getPengajuan() + " (" + row.getRuangan() + ")");

        ButtonType btnSimpan = new ButtonType("Simpan Catatan", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnSimpan, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 10, 20));

        ComboBox<String> formStatus = new ComboBox<>(listStatus);
        formStatus.setValue(row.getStatus());

        TextArea taHasil = new TextArea("-".equals(row.getHasilPemeriksaan()) ? "" : row.getHasilPemeriksaan());
        taHasil.setPromptText("Tuliskan temuan atau hasil pemeriksaan teknisi...");
        taHasil.setPrefRowCount(3);
        taHasil.setWrapText(true);

        TextArea taTindakan = new TextArea("-".equals(row.getTindakanPemeliharaan()) ? "" : row.getTindakanPemeliharaan());
        taTindakan.setPromptText("Tuliskan tindakan perbaikan atau pemeliharaan yang dilakukan...");
        taTindakan.setPrefRowCount(3);
        taTindakan.setWrapText(true);

        grid.addRow(0, new Label("Status:"), formStatus);
        grid.addRow(1, new Label("Hasil Pemeriksaan:"), taHasil);
        grid.addRow(2, new Label("Tindakan Pemeliharaan:"), taTindakan);

        dialog.getDialogPane().setContent(grid);

        Optional<ButtonType> result = dialog.showAndWait();
        if (result.isPresent() && result.get() == btnSimpan) {
            String hasilBaru = taHasil.getText().trim().isEmpty() ? "-" : taHasil.getText().trim();
            String tindakanBaru = taTindakan.getText().trim().isEmpty() ? "-" : taTindakan.getText().trim();
            String statusBaru = formStatus.getValue();

            row.setHasilPemeriksaan(hasilBaru);
            row.setTindakanPemeliharaan(tindakanBaru);
            row.setStatus(statusBaru);
            row.addRiwayat(formatLog(
                "Status: " + statusBaru + " | Hasil: " + hasilBaru + " | Tindakan: " + tindakanBaru
            ));
            tblKelolaPengajuan.refresh();
        }
    }

    private String formatLog(String pesan) {
        String user = SidebarController.currentUsername == null ? "user" : SidebarController.currentUsername;
        return LocalDateTime.now().format(LOG_FORMAT) + " | " + user + " | " + pesan;
    }

    public static class KelolaPengajuanRow {
        private final String id;
        private String pengajuan;
        private String deskripsi;
        private String ruangan;
        private String asset;
        private String dokumentasi;
        private String urgensi;
        private String status;
        private String aksesUser;
        private String hasilPemeriksaan;
        private String tindakanPemeliharaan;
        private final List<String> riwayat = new ArrayList<>();

        public KelolaPengajuanRow(String id, String pengajuan, String deskripsi, String ruangan,
                            String asset, String dokumentasi, String urgensi, String status,
                            String aksesUser, String hasilPemeriksaan, String tindakanPemeliharaan) {
            this.id = id;
            this.pengajuan = pengajuan;
            this.deskripsi = deskripsi;
            this.ruangan = ruangan;
            this.asset = asset;
            this.dokumentasi = dokumentasi;
            this.urgensi = urgensi;
            this.status = status;
            this.aksesUser = aksesUser;
            this.hasilPemeriksaan = hasilPemeriksaan;
            this.tindakanPemeliharaan = tindakanPemeliharaan;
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
        public String getHasilPemeriksaan() { return hasilPemeriksaan; }
        public void setHasilPemeriksaan(String hasilPemeriksaan) { this.hasilPemeriksaan = hasilPemeriksaan; }
        public String getTindakanPemeliharaan() { return tindakanPemeliharaan; }
        public void setTindakanPemeliharaan(String tindakanPemeliharaan) { this.tindakanPemeliharaan = tindakanPemeliharaan; }

        public List<String> getRiwayat() { return riwayat; }
        public void addRiwayat(String log) { this.riwayat.add(log); }
        public String getRiwayatText() {
            return riwayat.isEmpty() ? "Belum ada riwayat." : String.join("\n", riwayat);
        }
    }
}
