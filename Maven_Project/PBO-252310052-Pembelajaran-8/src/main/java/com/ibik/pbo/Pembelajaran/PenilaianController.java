package com.ibik.pbo.Pembelajaran;

import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class PenilaianController {
    @FXML private TextField npmField;
    @FXML private TextField namaField;
    @FXML private ToggleGroup nilaiGroup;
    @FXML private TableView<Mahasiswa> tabelMahasiswa;
    @FXML private TableColumn<Mahasiswa, String> npmColumn;
    @FXML private TableColumn<Mahasiswa, String> namaColumn;
    @FXML private TableColumn<Mahasiswa, String> nilaiColumn;

    private final GradeRepository grades = new GradeRepository();
    private final ObservableList<Mahasiswa> dataNilai = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        npmColumn.setCellValueFactory(cell -> cell.getValue().npmProperty());
        namaColumn.setCellValueFactory(cell -> cell.getValue().namaProperty());
        nilaiColumn.setCellValueFactory(cell -> cell.getValue().nilaiProperty());
        tabelMahasiswa.setItems(dataNilai);
        tabelMahasiswa.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selected) -> {
            if (selected != null) {
                npmField.setText(selected.getNpm());
                namaField.setText(selected.getNama());
                nilaiGroup.getToggles().stream()
                        .map(RadioButton.class::cast)
                        .filter(button -> button.getText().equals(selected.getNilai()))
                        .findFirst()
                        .ifPresent(button -> nilaiGroup.selectToggle(button));
            }
        });
        reloadGrades();
    }

    @FXML
    private void save() {
        String npm = npmField.getText().trim();
        String nama = namaField.getText().trim().toUpperCase(java.util.Locale.ROOT);
        Object toggle = nilaiGroup.getSelectedToggle();
        if (npm.isEmpty() || nama.isEmpty() || toggle == null) {
            UiAlerts.show(Alert.AlertType.WARNING, "Input kosong", "NPM, nama, dan nilai wajib diisi.");
            return;
        }
        String nilai = ((RadioButton) toggle).getText();
        try {
            grades.save(new Mahasiswa(npm, nama, nilai));
            reloadGrades();
            clear();
        } catch (SQLException exception) {
            UiAlerts.show(Alert.AlertType.ERROR, "Gagal menyimpan nilai", exception.getMessage());
        }
    }

    @FXML
    private void delete() {
        Mahasiswa selected = tabelMahasiswa.getSelectionModel().getSelectedItem();
        if (selected == null) {
            UiAlerts.show(Alert.AlertType.WARNING, "Pilih data", "Pilih baris mahasiswa yang ingin dihapus.");
            return;
        }
        try {
            grades.delete(selected.getNpm());
            reloadGrades();
            clear();
        } catch (SQLException exception) {
            UiAlerts.show(Alert.AlertType.ERROR, "Gagal menghapus nilai", exception.getMessage());
        }
    }

    @FXML
    private void clear() {
        npmField.clear();
        namaField.clear();
        if (!nilaiGroup.getToggles().isEmpty()) {
            nilaiGroup.selectToggle(nilaiGroup.getToggles().get(0));
        }
        tabelMahasiswa.getSelectionModel().clearSelection();
    }

    @FXML
    private void exit() {
        Platform.exit();
    }

    private void reloadGrades() {
        try {
            dataNilai.setAll(grades.findAll());
        } catch (SQLException exception) {
            UiAlerts.show(Alert.AlertType.ERROR, "Gagal memuat nilai", exception.getMessage());
        }
    }
}
