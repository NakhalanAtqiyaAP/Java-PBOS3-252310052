package com.ibik.pbo.Pembelajaran;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.sql.SQLException;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController implements NavigableController {
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;

    private final AccountRepository accounts = new AccountRepository();
    private AppNavigator navigator;

    @Override
    public void setNavigator(AppNavigator navigator) {
        this.navigator = navigator;
    }

    @FXML
    private void openRegister() {
        try {
            navigator.show("/com/ibik/pbo/Pembelajaran/register.fxml", "Register", 480, 520);
        } catch (IOException exception) {
            UiAlerts.navigationError(exception);
        }
    }

    @FXML
    private void login() {
        String email = emailField.getText().trim();
        char[] password = passwordField.getText().toCharArray();
        if (email.isEmpty() || password.length == 0) {
            UiAlerts.show(Alert.AlertType.WARNING, "Peringatan", "Email dan password wajib diisi.");
            return;
        }

        try {
            Optional<String> accountName = accounts.authenticate(email, password);
            if (accountName.isPresent()) {
                UiAlerts.show(Alert.AlertType.INFORMATION, "Login berhasil",
                        "Selamat datang " + accountName.get());
                navigator.show("/com/ibik/pbo/Pembelajaran/penilaian.fxml", "Form Penilaian", 800, 480);
            } else {
                UiAlerts.show(Alert.AlertType.ERROR, "Login gagal", "Email atau password tidak sesuai.");
            }
        } catch (SQLException | GeneralSecurityException exception) {
            UiAlerts.show(Alert.AlertType.ERROR, "Kesalahan login", exception.getMessage());
        } catch (IOException exception) {
            UiAlerts.navigationError(exception);
        } finally {
            java.util.Arrays.fill(password, '\0');
        }
    }
}
