package praktikum8;

import java.io.IOException;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AppController {

    @FXML
    private TextField username;

    @FXML
    private TextField password;

    private int percobaanGagal = 0;
    private static final int MAKS_PERCOBAAN = 3;

    @FXML
    private void handleLogin() {
        String user = username.getText().trim();
        String pass = password.getText();

        if (user.isEmpty() || pass.isEmpty()) {
            tampilkanPeringatan(Alert.AlertType.WARNING, "Input Kosong", "Username dan password wajib diisi.");
            return;
        }

        if (user.equals("admin") && pass.equals("admin 123")) {
            percobaanGagal = 0;
            bukaDashboard();
        } else {
            percobaanGagal++;
            int sisa = MAKS_PERCOBAAN - percobaanGagal;

            if (percobaanGagal >= MAKS_PERCOBAAN) {
                tampilkanPeringatan(
                    Alert.AlertType.ERROR,
                    "Akses Ditolak",
                    "Anda sudah gagal login 3 kali. Aplikasi akan ditutup."
                );
                Platform.exit();
            } else {
                tampilkanPeringatan(
                    Alert.AlertType.ERROR,
                    "Login Gagal",
                    "Username atau password salah. Sisa percobaan: " + sisa
                );
                password.clear();
                password.requestFocus();
            }
        }
    }

    private void bukaDashboard() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/praktikum8/dashboard.fxml"));
            Stage stage = (Stage) username.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard KIIS IBIK");
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            tampilkanPeringatan(Alert.AlertType.ERROR, "Sistem Error", "Gagal memuat halaman dashboard.");
        }
    }

    private void tampilkanPeringatan(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}