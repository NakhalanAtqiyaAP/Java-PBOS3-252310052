package com.ibik.pbo.Pembelajaran;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

public class AppLogistik extends Application {
    private final ArrayList<ArrayList<String>> daftarPesanan = new ArrayList<>();
    private int urutanResi = 1;

    @Override
    public void start(Stage primaryStage) {
        mainMenu();
    }

    private void mainMenu() {
        while (true) {
            Alert menu = new Alert(Alert.AlertType.NONE);
            menu.setTitle("PT. XYZ Logistik");
            menu.setHeaderText("Sistem Pengiriman Barang Antar Pulau PT. XYZ");
            menu.setContentText("Pilih layanan yang tersedia:");

            ButtonType btnInput = new ButtonType("Input Pesanan");
            ButtonType btnTracking = new ButtonType("Tracking Pesanan");
            ButtonType btnCancel = ButtonType.CANCEL;

            menu.getButtonTypes().setAll(btnInput, btnTracking, btnCancel);
            Optional<ButtonType> pilihan = menu.showAndWait();

            if (pilihan.isEmpty() || pilihan.get() == btnCancel) {
                if (konfirmasiKeluar()) {
                    Platform.exit();
                    return;
                }
            } else if (pilihan.get() == btnInput) {
                inputPesanan();
            } else if (pilihan.get() == btnTracking) {
                trackingPesanan();
            }
        }
    }

    private void inputPesanan() {
        String pengirim = inputTeks("Input Pesanan", "Masukkan Nama Pengirim:");
        if (pengirim == null) return;

        String tujuan = inputTeks("Input Pesanan", "Masukkan Pulau / Kota Tujuan:");
        if (tujuan == null) return;

        Double berat = inputAngka("Input Pesanan", "Masukkan Berat Barang (gram, min kelipatan 100 gr):");
        if (berat == null) return;

        Double jarak = inputAngka("Input Pesanan", "Masukkan Jarak Tempuh (km, kelipatan 10 km):");
        if (jarak == null) return;

        long biayaBerat = (long) (Math.ceil(berat / 100.0) * 5000);
        long biayaJarak = (long) (Math.ceil(jarak / 10.0) * 8000);
        long totalHarga = biayaBerat + biayaJarak;

        String nomorResi = String.format("XYZ-%03d", urutanResi++);

        ArrayList<String> pesanan = new ArrayList<>();
        pesanan.add(nomorResi);
        pesanan.add(pengirim);
        pesanan.add(tujuan);
        pesanan.add(String.valueOf(berat));
        pesanan.add(String.valueOf(jarak));
        pesanan.add(formatRupiah(totalHarga));
        pesanan.add("Sedang Diproses / Dalam Pengiriman");

        daftarPesanan.add(pesanan);

        tampilkanDialog(
                Alert.AlertType.INFORMATION,
                "Pesanan Berhasil",
                "Pesanan tercatat!\n\n"
                        + "Nomor Resi : " + nomorResi + "\n"
                        + "Pengirim   : " + pengirim + "\n"
                        + "Tujuan     : " + tujuan + "\n"
                        + "Biaya Berat: " + formatRupiah(biayaBerat) + "\n"
                        + "Biaya Jarak: " + formatRupiah(biayaJarak) + "\n"
                        + "Total Biaya: " + formatRupiah(totalHarga)
        );
    }

    private void trackingPesanan() {
        if (daftarPesanan.isEmpty()) {
            tampilkanDialog(
                    Alert.AlertType.WARNING,
                    "Akses Ditolak",
                    "Belum ada data pesanan. Silakan lakukan Input Pesanan terlebih dahulu."
            );
            return;
        }

        String resiDicari = inputTeks("Tracking Pesanan", "Masukkan Nomor Resi (contoh: XYZ-001):");
        if (resiDicari == null) return;

        ArrayList<String> hasil = null;
        for (ArrayList<String> pesanan : daftarPesanan) {
            if (pesanan.get(0).equalsIgnoreCase(resiDicari)) {
                hasil = pesanan;
                break;
            }
        }

        if (hasil == null) {
            tampilkanDialog(Alert.AlertType.ERROR, "Error Info", "Data tidak ditemukan");
        } else {
            tampilkanDialog(
                    Alert.AlertType.INFORMATION,
                    "Hasil Pelacakan",
                    "Nomor Resi : " + hasil.get(0) + "\n"
                            + "Pengirim   : " + hasil.get(1) + "\n"
                            + "Tujuan     : " + hasil.get(2) + "\n"
                            + "Berat      : " + hasil.get(3) + " gr\n"
                            + "Jarak      : " + hasil.get(4) + " km\n"
                            + "Total Biaya: " + hasil.get(5) + "\n"
                            + "Status     : " + hasil.get(6)
            );
        }
    }

    private String inputTeks(String judul, String pesan) {
        while (true) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle(judul);
            dialog.setHeaderText(null);
            dialog.setContentText(pesan);

            Optional<String> input = dialog.showAndWait();
            if (input.isEmpty()) {
                if (konfirmasiKeluar()) {
                    Platform.exit();
                    System.exit(0);
                }
                return null;
            }

            String teks = input.get().trim();
            if (!teks.isEmpty()) {
                return teks;
            }
            tampilkanDialog(Alert.AlertType.WARNING, "Input Kosong", "Field ini tidak boleh kosong.");
        }
    }

    private Double inputAngka(String judul, String pesan) {
        while (true) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle(judul);
            dialog.setHeaderText(null);
            dialog.setContentText(pesan);

            Optional<String> input = dialog.showAndWait();
            if (input.isEmpty()) {
                if (konfirmasiKeluar()) {
                    Platform.exit();
                    System.exit(0);
                }
                return null;
            }

            try {
                double angka = Double.parseDouble(input.get().trim());
                if (angka <= 0) {
                    tampilkanDialog(Alert.AlertType.ERROR, "Error Info", "Masukan angka");
                    continue;
                }
                return angka;
            } catch (NumberFormatException e) {
                tampilkanDialog(Alert.AlertType.ERROR, "Error Info", "Masukan angka");
            }
        }
    }

    private boolean konfirmasiKeluar() {
        Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);
        konfirmasi.setTitle("Konfirmasi");
        konfirmasi.setHeaderText(null);
        konfirmasi.setContentText("Apakah anda ingin keluar ?");
        konfirmasi.getButtonTypes().setAll(ButtonType.YES, ButtonType.NO);

        Optional<ButtonType> jawaban = konfirmasi.showAndWait();
        return jawaban.isPresent() && jawaban.get() == ButtonType.YES;
    }

    private void tampilkanDialog(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    private String formatRupiah(long nominal) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return nf.format(nominal);
    }

    public static void main(String[] args) {
        launch(args);
    }
}