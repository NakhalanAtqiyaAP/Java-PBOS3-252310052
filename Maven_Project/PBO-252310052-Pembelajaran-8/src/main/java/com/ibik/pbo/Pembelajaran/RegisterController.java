package com.ibik.pbo.Pembelajaran;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.sql.SQLException;
import java.util.Arrays;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class RegisterController implements NavigableController {
    @FXML private TextField fullnameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private RadioButton femaleRadio;
    @FXML private RadioButton maleRadio;
    @FXML private ToggleGroup genderGroup;
    @FXML private ComboBox<String> citizenshipBox;

    private final AccountRepository accounts = new AccountRepository();
    private AppNavigator navigator;

    @FXML
    private void initialize() {
        genderGroup.selectToggle(maleRadio);
        citizenshipBox.getItems().setAll("Indonesia", "Malaysia", "Singapura", "Jepang");
        citizenshipBox.setValue("Indonesia");
    }

    @Override
    public void setNavigator(AppNavigator navigator) {
        this.navigator = navigator;
    }

    @FXML
    private void register() {
        String fullname = fullnameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        char[] password = passwordField.getText().toCharArray();
        char[] confirmation = confirmPasswordField.getText().toCharArray();

        if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty()
                || password.length == 0 || confirmation.length == 0
                || genderGroup.getSelectedToggle() == null || citizenshipBox.getValue() == null) {
            UiAlerts.show(Alert.AlertType.WARNING, "Input kosong", "Semua kolom pendaftaran wajib diisi.");
            clearPasswords(password, confirmation);
            return;
        }
        if (!Arrays.equals(password, confirmation)) {
            UiAlerts.show(Alert.AlertType.WARNING, "Password tidak cocok", "Konfirmasi password tidak sesuai.");
            clearPasswords(password, confirmation);
            return;
        }

        String gender = femaleRadio.isSelected() ? "Female" : "Male";
        try {
            accounts.register(fullname, email, phone, password, gender, citizenshipBox.getValue());
            UiAlerts.show(Alert.AlertType.INFORMATION, "Registrasi berhasil", "Akun berhasil dibuat.");
            navigator.show("/com/ibik/pbo/Pembelajaran/login.fxml", "Login", 400, 260);
        } catch (SQLException | GeneralSecurityException exception) {
            UiAlerts.show(Alert.AlertType.ERROR, "Registrasi gagal", exception.getMessage());
        } catch (IOException exception) {
            UiAlerts.navigationError(exception);
        } finally {
            clearPasswords(password, confirmation);
        }
    }

    @FXML
    private void cancel() {
        try {
            navigator.show("/com/ibik/pbo/Pembelajaran/login.fxml", "Login", 400, 260);
        } catch (IOException exception) {
            UiAlerts.navigationError(exception);
        }
    }

    private static void clearPasswords(char[] password, char[] confirmation) {
        Arrays.fill(password, '\0');
        Arrays.fill(confirmation, '\0');
    }
}
