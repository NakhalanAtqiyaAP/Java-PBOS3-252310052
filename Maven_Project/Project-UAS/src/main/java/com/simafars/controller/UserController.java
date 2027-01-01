package com.simafars.controller;

import java.util.Optional;

import com.simafars.auth.AccessControl;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.TableRow;

public class UserController {

    @FXML private Button btnAddUser;
    @FXML private ComboBox<String> cbRole;

    @FXML private TableColumn<UserRow, Void> colAksi;
    @FXML private TableColumn<UserRow, String> colId;
    @FXML private TableColumn<UserRow, String> colUsername;
    @FXML private TableColumn<UserRow, String> colRole;
    @FXML private TableColumn<UserRow, String> colStatus;

    @FXML private Label lblTitle;
    @FXML private Label lblUserInfo;
    @FXML private TableView<UserRow> tblUser;
    @FXML private TextField txtSearch;

    private final ObservableList<UserRow> masterData = FXCollections.observableArrayList();
    private FilteredList<UserRow> filteredData;

    // data untuk dropdown
    // private final ObservableList<String> listUsername = FXCollections.observableArrayList(
    //     "Udin", "Mamat", "Budi", "Dudan", "Asep"
    // );
    private final ObservableList<String> listRole = FXCollections.observableArrayList(
        "Administrator", "Teknisi", "Manajemen", "Staff Rumah Sakit"
    );

    @FXML
    public void initialize() {
        lblUserInfo.setText(SidebarController.currentUsername + " - " + SidebarController.currentRole);

        //cek role user untuk akses menampilkan tombol 
        boolean isAdmin = AccessControl.canViewPengguna(SidebarController.currentRole);
        btnAddUser.setVisible(isAdmin);
        btnAddUser.setManaged(isAdmin);
        colAksi.setVisible(isAdmin);

        setupColumn();
        loadData();
        setupFilter();
        setupRowClick();

        //action column hanya ditampilkan untuk admin
        if (isAdmin) {
            setupActionColumn();
        }
    }

    // Render nilai kolom tabel
    private void setupColumn() {
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));
        colUsername.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getUsername()));
        colRole.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRole()));
        colStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
    }

    // stup untuk menampilkan modal detail
    private void setupRowClick() {
    tblUser.setRowFactory(tv -> {
        TableRow<UserRow> row = new TableRow<>();
        row.setOnMouseClicked(event -> {
            if (!row.isEmpty() && event.getClickCount() == 2) {
                showDetailModal(row.getItem());
            }
        });
        return row;
    });
}
    // Load data dummy 
    private void loadData() {
        masterData.addAll(
            new UserRow("A001", "Udin", "Administrator", "Aktif"),
            new UserRow("A002", "Mamat", "Teknisi", "Aktif"),
            new UserRow("A003", "Budi", "Manajemen", "Nonaktif"),
            new UserRow("A004", "Dudan", "Staff Rumah Sakit", "Aktif"),
            new UserRow("A005", "Asep", "Administrator", "Nonaktif")
        );
    }

    private void setupFilter() {
        //nilai awal di isi semua role, lalu di isi list role yang ada di listRole
        cbRole.getItems().add("Semua Role");
        cbRole.getItems().addAll(listRole);
        cbRole.setValue("Semua Role");

        //filter awal untuk menampilkan semua data
        filteredData = new FilteredList<>(masterData, p -> true);
        tblUser.setItems(filteredData);

        //mengganti filter saat user mengetik di txtSearch atau memilih role di cbRole
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> useFilter());
        cbRole.valueProperty().addListener((obs, oldVal, newVal) -> useFilter());
    }

    //fungsi untuk memfilter data berdasarkan keyword dan role yang dipilih
    private void useFilter() {
        //mengambil keyword dari txtSearch dan role dari cbRole
        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String Role = cbRole.getValue();

        //menyaring data berdasarkan search dan dropbox
        filteredData.setPredicate(User -> {
            boolean matchSearch = keyword.isEmpty()
                || User.getId().toLowerCase().contains(keyword)
                || User.getUsername().toLowerCase().contains(keyword);
            boolean matchRole = Role == null || Role.equals("Semua Role")
                || User.getRole().equals(Role);

            return matchSearch && matchRole;
        });
    }

    private void showDetailModal(UserRow user) {
    Dialog<Void> dialog = new Dialog<>();
    dialog.setTitle("Detail user - " + user.getId());
    dialog.setHeaderText(user.getUsername());
    dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

    GridPane grid = new GridPane();
    grid.setHgap(16);
    grid.setVgap(10);
    grid.setPadding(new Insets(20, 24, 12, 24));

    int rowIndex = 0;
    grid.addRow(rowIndex++, new Label("ID user:"), new Label(user.getId()));
    grid.addRow(rowIndex++, new Label("Username:"), new Label(user.getUsername()));
    grid.addRow(rowIndex++, new Label("Role:"), new Label(user.getRole()));
    grid.addRow(rowIndex++, new Label("Status:"), new Label(user.getStatus()));
    dialog.getDialogPane().setContent(grid);
    dialog.showAndWait();
}

    private void setupActionColumn() {
        // menambahkan tombol edit dan toggle status di kolom aksi
        colAksi.setCellFactory(param -> new TableCell<>() {
            private final Button btnEdit = new Button("Edit");
            private final Button btnToggle = new Button();
            private final HBox container = new HBox(6, btnEdit, btnToggle);

            {
                container.setAlignment(Pos.CENTER);
                btnEdit.setStyle(
                    "-fx-background-color: #0e7490; -fx-text-fill: white; " +
                    "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                );

                
                btnEdit.setOnAction(event -> {
                    // Mendapatkan baris data yang sesuai dengan tombol yang diklik
                    UserRow row = getTableView().getItems().get(getIndex());
                    // Membuka form edit dengan data yang ada
                    openFormUser(row);
                });

                btnToggle.setOnAction(event -> {
                    // Mendapatkan baris data yang sesuai dengan tombol yang diklik
                    UserRow row = getTableView().getItems().get(getIndex());
                    // Toggle status antara "Aktif" dan "Nonaktif"
                    boolean sedangAktif = "Aktif".equalsIgnoreCase(row.getStatus());
                    // Mengubah status
                    row.setStatus(sedangAktif ? "Nonaktif" : "Aktif");
                    // Refresh tabel untuk memperbarui tampilan
                    tblUser.refresh();
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    UserRow row = getTableView().getItems().get(getIndex());
                    if ("Aktif".equalsIgnoreCase(row.getStatus())) {
                        btnToggle.setText("Nonaktifkan");
                        btnToggle.setStyle(
                            "-fx-background-color: #ef4444; -fx-text-fill: white; " +
                            "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                        );
                    } else {
                        btnToggle.setText("Aktifkan");
                        btnToggle.setStyle(
                            "-fx-background-color: #16a34a; -fx-text-fill: white; " +
                            "-fx-background-radius: 5px; -fx-cursor: hand; -fx-font-size: 11px;"
                        );
                    }
                    setGraphic(container);
                }
            }
        });
    }


    @FXML
    void handleAddUser(ActionEvent event) {
        // Membuka form untuk menambahkan user baru -> parameter null menandakan untuk menabahkan user baru
        openFormUser(null);
    }

    private void openFormUser(UserRow existing) {
        // Menentukan apakah ini adalah edit atau tambah baru
        boolean isEdit = existing != null;

        Dialog<UserRow> dialog = new Dialog<>();
        dialog.setTitle(isEdit ? "Edit Data User" : "Tambah User Baru");
        dialog.setHeaderText(isEdit ? "Perbarui informasi User " + existing.getId() : "Masukkan detail User baru");

        // Membuat tombol Simpan dan Cancel
        ButtonType btnSimpanType = new ButtonType("Simpan", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnSimpanType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 10, 20));

        TextField tfId = new TextField(isEdit ? existing.getId() : generateNextId());
        // Jika sedang edit, ID tidak bisa diubah
        tfId.setDisable(isEdit);
        TextField tfUsername = new TextField(isEdit ? existing.getUsername() : "");
        ComboBox<String> formRole = new ComboBox<>(listRole);
        //
        formRole.setValue(isEdit ? existing.getRole() : listRole.get(0));

        grid.addRow(0, new Label("ID User:"), tfId);
        grid.addRow(1, new Label("Nama User:"), tfUsername);
        grid.addRow(2, new Label("Role:"), formRole);

        dialog.getDialogPane().setContent(grid);

        // Mengatur konversi hasil dialog menjadi objek UserRow
        dialog.setResultConverter(btn -> {
            if (btn == btnSimpanType) {
                //jika username kosong makan muncul alert dan mengembalikan null, jika terisi maka membuat objek baru
                if (tfUsername.getText().trim().isEmpty()) {
                    Alert alert = new Alert(Alert.AlertType.WARNING, "Nama User tidak boleh kosong!");
                    alert.showAndWait();
                    return null;
                }
                // Jika sedang edit, status tetap sama, jika tambah baru, status default adalah "Aktif"
                return new UserRow(
                    tfId.getText().trim(),
                    tfUsername.getText().trim(),
                    formRole.getValue(),
                    isEdit ? existing.getStatus() : "Aktif"
                );
            }
            return null;
        });
        //mengecek hasil data, melakukan pembaruan pada data lama dengan databaru atau menambahkan data baru
        Optional<UserRow> hasil = dialog.showAndWait();
        hasil.ifPresent(row -> {
            if (isEdit) {
                existing.setUsername(row.getUsername());
                existing.setRole(row.getRole());
                tblUser.refresh();
            } else {
                masterData.add(row);
            }
        });
    }

    private String generateNextId() {
        return String.format("A%03d", masterData.size() + 1);
    }

    public static class UserRow {
        private final String id;
        private String Username;
        private String Role;
        private String status;

        public UserRow(String id, String Username, String Role,
                         String status) {
            this.id = id;
            this.Username = Username;
            this.Role = Role;
            this.status = status;
        }

        public String getId() { return id; }
        public String getUsername() { return Username; }
        public void setUsername(String Username) { this.Username = Username; }
        public String getRole() { return Role; }
        public void setRole(String Role) { this.Role = Role; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}
