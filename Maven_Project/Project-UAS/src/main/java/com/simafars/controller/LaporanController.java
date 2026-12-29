package com.simafars.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;

public class LaporanController {

    @FXML private Label lblTitle;
    @FXML private Label lblUserInfo;
    @FXML private Label lblTotalAset;
    @FXML private Label lblAsetBermasalah;
    @FXML private Label lblRuanganAktif;
    @FXML private Label lblTotalPengajuan;

    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cbRuangan;
    @FXML private ComboBox<String> cbKategori;
    @FXML private ComboBox<String> cbStatus;

    @FXML private TableView<AsetRekapRow> tblRekapAset;
    @FXML private TableColumn<AsetRekapRow, String> colAsetId;
    @FXML private TableColumn<AsetRekapRow, String> colAsetNama;
    @FXML private TableColumn<AsetRekapRow, String> colAsetKategori;
    @FXML private TableColumn<AsetRekapRow, String> colAsetRuangan;
    @FXML private TableColumn<AsetRekapRow, String> colAsetKondisi;
    @FXML private TableColumn<AsetRekapRow, String> colAsetStatus;

    @FXML private TableView<RuanganRekapRow> tblRekapRuangan;
    @FXML private TableColumn<RuanganRekapRow, String> colRngId;
    @FXML private TableColumn<RuanganRekapRow, String> colRngNama;
    @FXML private TableColumn<RuanganRekapRow, String> colRngLokasi;
    @FXML private TableColumn<RuanganRekapRow, String> colRngFungsi;
    @FXML private TableColumn<RuanganRekapRow, String> colRngAset;
    @FXML private TableColumn<RuanganRekapRow, String> colRngStatus;

    @FXML private TableView<RiwayatRekapRow> tblRekapRiwayat;
    @FXML private TableColumn<RiwayatRekapRow, String> colPrwId;
    @FXML private TableColumn<RiwayatRekapRow, String> colPrwJudul;
    @FXML private TableColumn<RiwayatRekapRow, String> colPrwRuangan;
    @FXML private TableColumn<RiwayatRekapRow, String> colPrwAsset;
    @FXML private TableColumn<RiwayatRekapRow, String> colPrwUrgensi;
    @FXML private TableColumn<RiwayatRekapRow, String> colPrwStatus;
    @FXML private TableColumn<RiwayatRekapRow, String> colPrwTanggal;

    private final ObservableList<AsetRekapRow> dataAset = FXCollections.observableArrayList();
    private final ObservableList<RuanganRekapRow> dataRuangan = FXCollections.observableArrayList();
    private final ObservableList<RiwayatRekapRow> dataRiwayat = FXCollections.observableArrayList();

    private FilteredList<AsetRekapRow> filteredAset;
    private FilteredList<RuanganRekapRow> filteredRuangan;
    private FilteredList<RiwayatRekapRow> filteredRiwayat;

    @FXML
    public void initialize() {
        lblUserInfo.setText(SidebarController.currentUsername + " - " + SidebarController.currentRole);

        setupColumns();
        loadData();
        updateSummaryCards();
        setupFilter();
        setupRowClick();
    }

    private void setupColumns() {
        colAsetId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));
        colAsetNama.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNama()));
        colAsetKategori.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKategori()));
        colAsetRuangan.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRuangan()));
        colAsetKondisi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKondisi()));
        colAsetStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        colRngId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));
        colRngNama.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNama()));
        colRngLokasi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLokasi()));
        colRngFungsi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFungsi()));
        colRngAset.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPersebaranAset()));
        colRngStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        colPrwId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));
        colPrwJudul.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getJudul()));
        colPrwRuangan.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRuangan()));
        colPrwAsset.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKategori()));
        colPrwUrgensi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getUrgensi()));
        colPrwStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        colPrwTanggal.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTanggalUpdate()));
    }

    private void loadData() {
        dataAset.addAll(
            new AsetRekapRow("AST-001", "Ventilator Philips V60", "Alat Medis", "ICU - Lantai 2", "Baik", "Aktif"),
            new AsetRekapRow("AST-002", "AC Central Daikin 5 PK", "Fasilitas HVAC", "Ruang Operasi 1", "Perlu Servis", "Aktif"),
            new AsetRekapRow("AST-003", "Defibrillator Zoll R", "Alat Medis", "UGD - Bed 3", "Baik", "Aktif"),
            new AsetRekapRow("AST-004", "Autoclave Tuttnauer", "Alat Sterilisasi", "Ruang Sterilisasi", "Rusak Ringan", "Aktif"),
            new AsetRekapRow("AST-005", "Generator Darurat 250kVA", "MEP / Utilitas", "Ruang Utilitas MEP", "Baik", "Aktif")
        );

        dataRuangan.addAll(
            new RuanganRekapRow("R-001", "Ruang Operasi 1", "Gedung A - Lantai 2", "Operasi Bedah", "AC Central Daikin 5 PK", "Aktif"),
            new RuanganRekapRow("R-002", "ICU - Lantai 2", "Gedung A - Lantai 2", "Perawatan Intensif", "Ventilator Philips V60", "Aktif"),
            new RuanganRekapRow("R-003", "UGD - Bed 3", "Gedung A - Lantai 1", "Gawat Darurat", "Defibrillator Zoll R", "Nonaktif"),
            new RuanganRekapRow("R-004", "Ruang Sterilisasi", "Gedung B - Lantai 1", "Sterilisasi Alat Medis", "Autoclave Tuttnauer", "Aktif"),
            new RuanganRekapRow("R-005", "Ruang Utilitas MEP", "Gedung Utilitas", "Listrik & Generator", "Generator Darurat 250kVA", "Aktif")
        );

        dataRiwayat.addAll(
            new RiwayatRekapRow("PGJ-001", "Perbaikan Sterilizer", "Ruang Sterilisasi", "Alat Sterilisasi", "Tinggi", "Menunggu", "27-12-2026 08:30",
                "Belum ada hasil pemeriksaan.", "Belum ada tindakan.", "27-12-2026 08:30 | admin | Pengajuan dibuat (Status: Menunggu)"),
            new RiwayatRekapRow("PGJ-002", "Servis AC Ruang Operasi", "Ruang Operasi 1", "Fasilitas HVAC", "Sedang", "Diproses", "26-12-2026 13:00",
                "Saluran pembuangan kondensat tersumbat lumut.", "Sedang dilakukan pembersihan pipa drainase.",
                "26-12-2026 10:15 | staff1 | Pengajuan dibuat (Status: Menunggu)\n26-12-2026 13:00 | teknisi | Status diubah ke Diproses, pemeriksaan awal dicatat."),
            new RiwayatRekapRow("PGJ-003", "Cek Ventilator", "ICU - Lantai 2", "Alat Medis", "Kritis", "Selesai", "25-12-2026 11:20",
                "Konektor daya internal longgar.", "Kabel daya diganti dan unit lolos uji kalibrasi.",
                "25-12-2026 09:00 | admin | Pengajuan dibuat (Status: Menunggu)\n25-12-2026 11:20 | teknisi | Perbaikan selesai dan status diubah ke Selesai.")
        );
    }

    private void updateSummaryCards() {
        long bermasalah = dataAset.stream()
            .filter(a -> !"Baik".equalsIgnoreCase(a.getKondisi()))
            .count();
        long ruanganAktif = dataRuangan.stream()
            .filter(r -> "Aktif".equalsIgnoreCase(r.getStatus()))
            .count();

        lblTotalAset.setText(String.valueOf(dataAset.size()));
        lblAsetBermasalah.setText(String.valueOf(bermasalah));
        lblRuanganAktif.setText(String.valueOf(ruanganAktif));
        lblTotalPengajuan.setText(String.valueOf(dataRiwayat.size()));
    }

    private void setupFilter() {
        cbRuangan.getItems().addAll(
            "Semua Ruangan", "ICU - Lantai 2", "UGD - Bed 3", "Ruang Operasi 1", "Ruang Sterilisasi", "Ruang Utilitas MEP"
        );
        cbRuangan.setValue("Semua Ruangan");

        cbKategori.getItems().addAll(
            "Semua Kategori", "Alat Medis", "Fasilitas HVAC", "Alat Sterilisasi", "MEP / Utilitas"
        );
        cbKategori.setValue("Semua Kategori");

        cbStatus.getItems().addAll(
            "Semua Status", "Aktif", "Nonaktif", "Menunggu", "Diproses", "Selesai", "Ditolak"
        );
        cbStatus.setValue("Semua Status");

        filteredAset = new FilteredList<>(dataAset, p -> true);
        filteredRuangan = new FilteredList<>(dataRuangan, p -> true);
        filteredRiwayat = new FilteredList<>(dataRiwayat, p -> true);

        tblRekapAset.setItems(filteredAset);
        tblRekapRuangan.setItems(filteredRuangan);
        tblRekapRiwayat.setItems(filteredRiwayat);

        txtSearch.textProperty().addListener((obs, o, n) -> applyFilter());
        cbRuangan.valueProperty().addListener((obs, o, n) -> applyFilter());
        cbKategori.valueProperty().addListener((obs, o, n) -> applyFilter());
        cbStatus.valueProperty().addListener((obs, o, n) -> applyFilter());

        applyFilter();
    }

    private void applyFilter() {
        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String ruangan = cbRuangan.getValue();
        String kategori = cbKategori.getValue();
        String status = cbStatus.getValue();

        filteredAset.setPredicate(a -> {
            boolean matchKey = keyword.isEmpty()
                || a.getId().toLowerCase().contains(keyword)
                || a.getNama().toLowerCase().contains(keyword)
                || a.getKondisi().toLowerCase().contains(keyword);
            boolean matchRng = ruangan == null || "Semua Ruangan".equals(ruangan) || a.getRuangan().equals(ruangan);
            boolean matchKat = kategori == null || "Semua Kategori".equals(kategori) || a.getKategori().equals(kategori);
            boolean matchSt = status == null || "Semua Status".equals(status) || a.getStatus().equals(status);
            return matchKey && matchRng && matchKat && matchSt;
        });

        filteredRuangan.setPredicate(r -> {
            boolean matchKey = keyword.isEmpty()
                || r.getId().toLowerCase().contains(keyword)
                || r.getNama().toLowerCase().contains(keyword)
                || r.getPersebaranAset().toLowerCase().contains(keyword);
            boolean matchRng = ruangan == null || "Semua Ruangan".equals(ruangan) || r.getNama().equals(ruangan);
            boolean matchSt = status == null || "Semua Status".equals(status) || r.getStatus().equals(status);
            return matchKey && matchRng && matchSt;
        });

        filteredRiwayat.setPredicate(p -> {
            boolean matchKey = keyword.isEmpty()
                || p.getId().toLowerCase().contains(keyword)
                || p.getJudul().toLowerCase().contains(keyword)
                || p.getRiwayat().toLowerCase().contains(keyword);
            boolean matchRng = ruangan == null || "Semua Ruangan".equals(ruangan) || p.getRuangan().equals(ruangan);
            boolean matchKat = kategori == null || "Semua Kategori".equals(kategori) || p.getKategori().equals(kategori);
            boolean matchSt = status == null || "Semua Status".equals(status) || p.getStatus().equals(status);
            return matchKey && matchRng && matchKat && matchSt;
        });
    }

   private void setupRowClick() {
        tblRekapAset.setRowFactory(tv -> {
            TableRow<AsetRekapRow> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 2) {
                    showDetailModal(row.getItem());
                }
            });
            return row;
        });

        tblRekapRuangan.setRowFactory(tv -> {
            TableRow<RuanganRekapRow> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 2) {
                    showDetailModal(row.getItem());
                }
            });
            return row;
        });

        tblRekapRiwayat.setRowFactory(tv -> {
            TableRow<RiwayatRekapRow> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 2) {
                    showDetailModal(row.getItem());
                }
            });
            return row;
        });
    }

    private void showDetailModal(AsetRekapRow item) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Detail Aset - " + item.getId());
        dialog.setHeaderText(item.getNama());
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 24, 12, 24));

        int r = 0;
        grid.addRow(r++, new Label("ID Aset:"), new Label(item.getId()));
        grid.addRow(r++, new Label("Nama Aset:"), new Label(item.getNama()));
        grid.addRow(r++, new Label("Kategori:"), new Label(item.getKategori()));
        grid.addRow(r++, new Label("Ruangan:"), new Label(item.getRuangan()));
        grid.addRow(r++, new Label("Kondisi:"), new Label(item.getKondisi()));
        grid.addRow(r++, new Label("Status:"), new Label(item.getStatus()));

        dialog.getDialogPane().setContent(grid);
        dialog.showAndWait();
    }

    private void showDetailModal(RuanganRekapRow item) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Detail Ruangan - " + item.getId());
        dialog.setHeaderText(item.getNama());
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 24, 12, 24));

        int r = 0;
        grid.addRow(r++, new Label("ID Ruangan:"), new Label(item.getId()));
        grid.addRow(r++, new Label("Nama Ruangan:"), new Label(item.getNama()));
        grid.addRow(r++, new Label("Lokasi:"), new Label(item.getLokasi()));
        grid.addRow(r++, new Label("Fungsi:"), new Label(item.getFungsi()));

        Label lblAset = new Label(item.getPersebaranAset());
        lblAset.setWrapText(true);
        lblAset.setMaxWidth(280);
        grid.addRow(r++, new Label("Persebaran Aset:"), lblAset);
        grid.addRow(r++, new Label("Status:"), new Label(item.getStatus()));

        dialog.getDialogPane().setContent(grid);
        dialog.showAndWait();
    }
    
        private void showDetailModal(RiwayatRekapRow item) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Detail Riwayat - " + item.getId());
        dialog.setHeaderText(item.getJudul() + " (" + item.getRuangan() + ")");
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 24, 12, 24));

        int r = 0;
        grid.addRow(r++, new Label("ID:"), new Label(item.getId()));
        grid.addRow(r++, new Label("Kategori Aset:"), new Label(item.getKategori()));
        grid.addRow(r++, new Label("Urgensi / Status:"), new Label(item.getUrgensi() + " / " + item.getStatus()));
        grid.addRow(r++, new Label("Terakhir Update:"), new Label(item.getTanggalUpdate()));

        TextArea taHasil = new TextArea(item.getHasilPemeriksaan());
        taHasil.setEditable(false);
        taHasil.setWrapText(true);
        taHasil.setPrefRowCount(2);
        taHasil.setPrefWidth(340);
        grid.addRow(r++, new Label("Hasil Pemeriksaan:"), taHasil);

        TextArea taTindakan = new TextArea(item.getTindakan());
        taTindakan.setEditable(false);
        taTindakan.setWrapText(true);
        taTindakan.setPrefRowCount(2);
        taTindakan.setPrefWidth(340);
        grid.addRow(r++, new Label("Tindakan:"), taTindakan);

        TextArea taRiwayat = new TextArea(item.getRiwayat());
        taRiwayat.setEditable(false);
        taRiwayat.setWrapText(true);
        taRiwayat.setPrefRowCount(4);
        taRiwayat.setPrefWidth(340);
        grid.addRow(r++, new Label("Log Riwayat:"), taRiwayat);

        dialog.getDialogPane().setContent(grid);
        dialog.showAndWait();
    }


    public static class AsetRekapRow {
        private final String id, nama, kategori, ruangan, kondisi, status;
        public AsetRekapRow(String id, String nama, String kategori, String ruangan, String kondisi, String status) {
            this.id = id; this.nama = nama; this.kategori = kategori;
            this.ruangan = ruangan; this.kondisi = kondisi; this.status = status;
        }
        public String getId() { return id; }
        public String getNama() { return nama; }
        public String getKategori() { return kategori; }
        public String getRuangan() { return ruangan; }
        public String getKondisi() { return kondisi; }
        public String getStatus() { return status; }
    }

    public static class RuanganRekapRow {
        private final String id, nama, lokasi, fungsi, persebaranAset, status;
        public RuanganRekapRow(String id, String nama, String lokasi, String fungsi, String persebaranAset, String status) {
            this.id = id; this.nama = nama; this.lokasi = lokasi;
            this.fungsi = fungsi; this.persebaranAset = persebaranAset; this.status = status;
        }
        public String getId() { return id; }
        public String getNama() { return nama; }
        public String getLokasi() { return lokasi; }
        public String getFungsi() { return fungsi; }
        public String getPersebaranAset() { return persebaranAset; }
        public String getStatus() { return status; }
    }

    public static class RiwayatRekapRow {
        private final String id, judul, ruangan, kategori, urgensi, status, tanggalUpdate, hasilPemeriksaan, tindakan, riwayat;
        public RiwayatRekapRow(String id, String judul, String ruangan, String kategori, String urgensi,
                               String status, String tanggalUpdate, String hasilPemeriksaan, String tindakan, String riwayat) {
            this.id = id; this.judul = judul; this.ruangan = ruangan; this.kategori = kategori;
            this.urgensi = urgensi; this.status = status; this.tanggalUpdate = tanggalUpdate;
            this.hasilPemeriksaan = hasilPemeriksaan; this.tindakan = tindakan; this.riwayat = riwayat;
        }
        public String getId() { return id; }
        public String getJudul() { return judul; }
        public String getRuangan() { return ruangan; }
        public String getKategori() { return kategori; }
        public String getUrgensi() { return urgensi; }
        public String getStatus() { return status; }
        public String getTanggalUpdate() { return tanggalUpdate; }
        public String getHasilPemeriksaan() { return hasilPemeriksaan; }
        public String getTindakan() { return tindakan; }
        public String getRiwayat() { return riwayat; }
    }
}
