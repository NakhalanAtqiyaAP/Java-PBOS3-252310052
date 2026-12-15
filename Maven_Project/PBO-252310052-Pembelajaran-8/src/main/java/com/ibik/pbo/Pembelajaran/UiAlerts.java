package com.ibik.pbo.Pembelajaran;

import javafx.scene.control.Alert;

final class UiAlerts {
    private UiAlerts() {
    }

    static void show(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    static void navigationError(Exception exception) {
        show(Alert.AlertType.ERROR, "Kesalahan", "Halaman tidak dapat dibuka: " + exception.getMessage());
    }
}
