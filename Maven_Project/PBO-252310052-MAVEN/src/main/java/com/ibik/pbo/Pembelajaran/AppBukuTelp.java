package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import java.util.Optional;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

public class AppBukuTelp extends Application {

    private final ArrayList<String> header = new ArrayList<>();
    private final ArrayList<ArrayList<String>> dataBukuTelp = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        dataAwal();
        mainMenu();
    }

    private void dataAwal() {
        header.add("Nama Lengkap");
        header.add("Alamat");
        header.add("No Telp");

        tambahKontak("Septian Cahyadi", "Dramaga cantik residance II, Bogor", "+62 899-9506-210");
        tambahKontak("Isnan Mulia", "Jl.Manunggal, Bogor", "+62 819-3208-0875");
        tambahKontak("Edi Nurachmand", "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384");
    }

    private void tambahKontak(String nama, String alamat, String noTelp) {
        ArrayList<String> baris = new ArrayList<>();
        baris.add(nama);
        baris.add(alamat);
        baris.add(noTelp);
        dataBukuTelp.add(baris);
    }

    private void mainMenu() {
        boolean berjalan = true;
        while (berjalan) {
            Alert menu = new Alert(Alert.AlertType.CONFIRMATION);
            menu.setTitle("Buku Telepon - JavaFX");
            menu.setHeaderText("Aplikasi Buku Telepon");
            menu.setContentText("Pilih aksi yang ingin dilakukan:");

            ButtonType btnTambah = new ButtonType("Tambah Data");
            ButtonType btnLihat = new ButtonType("Lihat Tabel Data");
            ButtonType btnKeluar = new ButtonType("Keluar");

            menu.getButtonTypes().setAll(btnTambah, btnLihat, btnKeluar);
            Optional<ButtonType> pilihan = menu.showAndWait();

            if (pilihan.isPresent() && pilihan.get() == btnTambah) {
                formTambahKontak();
            } else if (pilihan.isPresent() && pilihan.get() == btnLihat) {
                showData();
            } else {
                berjalan = false;
                Platform.exit();
            }
        }
    }

    private void formTambahKontak() {
        String nama = inputData("Form Buku Telepon", "Masukkan Nama Lengkap:");
        if (nama == null) return;

        String alamat = inputData("Form Buku Telepon", "Masukkan Alamat:");
        if (alamat == null) return;

        String noTelp = inputData("Form Buku Telepon", "Masukkan No Telp:");
        if (noTelp == null) return;

        tambahKontak(nama, alamat, noTelp);

        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Berhasil");
        info.setHeaderText(null);
        info.setContentText("Data kontak " + nama + " berhasil ditambahkan.");
        info.showAndWait();
    }

    private String inputData(String judul, String pesan) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);

        Optional<String> hasil = dialog.showAndWait();
        if (hasil.isPresent() && !hasil.get().trim().isEmpty()) {
            return hasil.get().trim();
        }
        return null;
    }

    private void showData() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s | %-38s | %-18s%n",
                header.get(0), header.get(1), header.get(2)));
        sb.append("-".repeat(82)).append("\n");

        for (ArrayList<String> baris : dataBukuTelp) {
            sb.append(String.format("%-20s | %-38s | %-18s%n",
                    baris.get(0), baris.get(1), baris.get(2)));
        }

        TextArea areaTeks = new TextArea(sb.toString());
        areaTeks.setEditable(false);
        areaTeks.setWrapText(false);
        areaTeks.setStyle("-fx-font-family: 'monospace'; -fx-font-size: 12px;");
        areaTeks.setPrefSize(650, 260);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Daftar Buku Telepon");
        alert.setHeaderText("Data Kontak Tersimpan (" + dataBukuTelp.size() + " kontak)");
        alert.getDialogPane().setContent(areaTeks);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}