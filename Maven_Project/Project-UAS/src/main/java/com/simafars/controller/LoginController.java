package com.simafars.controller;

import com.simafars.MainApp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private Label lblError;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUsername;

    @FXML
    public void initialize() {
        lblError.setText("");
    }

    @FXML
    void handleLogin(ActionEvent event) throws Exception {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Username dan password wajib diisi.");
            return;
        }

        String role = cekKredensialSementara(username, password);
        if (role != null) {
            lblError.setText("");
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Login Berhasil");
            alert.setHeaderText("Selamat datang, " + username);
            alert.showAndWait();
            SidebarController.currentUsername = username;
            SidebarController.currentRole = role;
            MainApp.setRoot("DashboardPage", "SIM-AFARS - " + role);
        } else {
            lblError.setText("Username atau password salah.");
        }
    }

    private String cekKredensialSementara(String username, String password) {
        if (username.equalsIgnoreCase("admin") && password.equals("admin123")) {
            return "Administrator";
        }
        if (username.equalsIgnoreCase("stafrs") && password.equals("staf123")) {
            return "Perawat";
        }
        if (username.equalsIgnoreCase("teknisi") && password.equals("tek123")) {
            return "Teknisi";
        }
        if (username.equalsIgnoreCase("manajemen") && password.equals("man123")) {
            return "Administrator";
        }
        return null;
    }
}
