package com.ibik.pbo.Pembelajaran;

import java.util.HashMap;
import java.util.Map;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Latihan08 extends Application {

    private Stage primaryStage;
    private final Map<String, String> akunTerdaftar = new HashMap<>();
    private final ObservableList<Mahasiswa> dataNilai = FXCollections.observableArrayList();

    public static class Mahasiswa {
        private final SimpleStringProperty npm;
        private final SimpleStringProperty nama;
        private final SimpleStringProperty nilai;

        public Mahasiswa(String npm, String nama, String nilai) {
            this.npm = new SimpleStringProperty(npm);
            this.nama = new SimpleStringProperty(nama);
            this.nilai = new SimpleStringProperty(nilai);
        }

        public String getNpm() { return npm.get(); }
        public void setNpm(String val) { npm.set(val); }

        public String getNama() { return nama.get(); }
        public void setNama(String val) { nama.set(val); }

        public String getNilai() { return nilai.get(); }
        public void setNilai(String val) { nilai.set(val); }
    }

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        akunTerdaftar.put("asdos.pbo@ibik.ac.id", "Asisten Dosen PBO");

        dataNilai.addAll(
            new Mahasiswa("212310018", "FATHURAHMAN AL FARIDZI", "B"),
            new Mahasiswa("212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C"),
            new Mahasiswa("212310020", "MUHAMAD SUBHAN RIZKI AFIA", "A")
        );

        tampilkanLogin();
        primaryStage.show();
    }

    private void tampilkanLogin() {
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);

        Label lblEmail = new Label("Email");
        TextField txtEmail = new TextField("asdos.pbo@ibik.ac.id");
        txtEmail.setPrefWidth(210);

        Label lblPass = new Label("Password");
        PasswordField txtPass = new PasswordField();
        txtPass.setText("123456");
        txtPass.setPrefWidth(210);

        CheckBox chkRemember = new CheckBox("Remember password ?");

        Button btnRegister = new Button("Register");
        btnRegister.setPrefWidth(95);
        Button btnLogin = new Button("Login");
        btnLogin.setPrefWidth(95);
        HBox boxTombol = new HBox(15, btnRegister, btnLogin);

        grid.add(lblEmail, 0, 0);
        grid.add(txtEmail, 1, 0);
        grid.add(lblPass, 0, 1);
        grid.add(txtPass, 1, 1);
        grid.add(chkRemember, 1, 2);
        grid.add(boxTombol, 1, 3);

        btnRegister.setOnAction(e -> tampilkanRegister());

        btnLogin.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String pass = txtPass.getText();

            if (email.isEmpty() || pass.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Email dan Password wajib diisi.");
                return;
            }

            if (akunTerdaftar.containsKey(email)) {
                String namaUser = akunTerdaftar.get(email);
                tampilkanAlert(Alert.AlertType.INFORMATION, "Data ditemukan", "Selamat datang " + namaUser);
                tampilkanFormPenilaian();
            } else {
                tampilkanAlert(Alert.AlertType.ERROR, "Data tidak ditemukan", "Email belum terdaftar. Silakan Register terlebih dahulu.");
            }
        });

        Label footer = new Label("copyright IBIK @ 2022");
        footer.setStyle("-fx-font-size: 11px;");

        VBox root = new VBox(20, grid, footer);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25, 30, 15, 30));

        primaryStage.setTitle("Login");
        primaryStage.setScene(new Scene(root, 400, 240));
        primaryStage.centerOnScreen();
    }

    private void tampilkanRegister() {
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);

        TextField txtFullname = new TextField();
        txtFullname.setPromptText("Febry D F");
        txtFullname.setPrefWidth(210);

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("febrid@ibik.ac.id");
        txtEmail.setPrefWidth(210);

        TextField txtPhone = new TextField();
        txtPhone.setPromptText("0813232323");
        txtPhone.setPrefWidth(210);

        TextField txtPassword = new TextField();
        txtPassword.setPromptText("Password");
        txtPassword.setPrefWidth(210);

        TextField txtConfirmPassword = new TextField();
        txtConfirmPassword.setPromptText("Confirm Password");
        txtConfirmPassword.setPrefWidth(210);

        ToggleGroup groupGender = new ToggleGroup();
        RadioButton rbFemale = new RadioButton("Female");
        RadioButton rbMale = new RadioButton("Male");
        rbFemale.setToggleGroup(groupGender);
        rbMale.setToggleGroup(groupGender);
        rbMale.setSelected(true);
        HBox boxGender = new HBox(20, rbFemale, rbMale);

        ComboBox<String> cmbCitizenship = new ComboBox<>();
        cmbCitizenship.getItems().addAll("Indonesia", "Malaysia", "Singapura", "Jepang");
        cmbCitizenship.setValue("Indonesia");
        cmbCitizenship.setPrefWidth(210);

        Button btnSubmit = new Button("Submit");
        btnSubmit.setPrefWidth(210);

        grid.add(new Label("Fullname"), 0, 0);
        grid.add(txtFullname, 1, 0);
        grid.add(new Label("Email"), 0, 1);
        grid.add(txtEmail, 1, 1);
        grid.add(new Label("Phone"), 0, 2);
        grid.add(txtPhone, 1, 2);
        grid.add(new Label("Password"), 0, 3);
        grid.add(txtPassword, 1, 3);
        grid.add(new Label("Confirm Password"), 0, 4);
        grid.add(txtConfirmPassword, 1, 4);
        grid.add(new Label("Gender"), 0, 5);
        grid.add(boxGender, 1, 5);
        grid.add(new Label("Citizenship"), 0, 6);
        grid.add(cmbCitizenship, 1, 6);
        grid.add(btnSubmit, 1, 7);

        btnSubmit.setOnAction(e -> {
            String fullname = txtFullname.getText().trim();
            String email = txtEmail.getText().trim();
            String phone = txtPhone.getText().trim();
            String password = txtPassword.getText().trim();
            String confirmPassword = txtConfirmPassword.getText().trim();
            String gender = rbFemale.isSelected() ? "Female" : "Male";
            String citizenship = cmbCitizenship.getValue();

            if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Input Kosong", "Semua kolom pendaftaran wajib diisi.");
                return;
            }

            akunTerdaftar.put(email, fullname);

            String ringkasan = "Data anda adalah:\n"
                    + "Fullname: " + fullname + "\n"
                    + "Email: " + email + "\n"
                    + "Phone: " + phone + "\n"
                    + "Password: " + password + "\n"
                    + "Confirm Password: " + confirmPassword + "\n"
                    + "Gender: " + gender + "\n"
                    + "Citizenship: " + citizenship;

            tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil ditambahkan", ringkasan);
            tampilkanLogin();
        });

        Label footer = new Label("copyright IBIK @ 2022");
        footer.setStyle("-fx-font-size: 11px;");

        VBox root = new VBox(20, grid, footer);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25, 30, 15, 30));

        primaryStage.setTitle("Register");
        primaryStage.setScene(new Scene(root, 400, 320));
        primaryStage.centerOnScreen();
    }

    private void tampilkanFormPenilaian() {
        MenuBar menuBar = new MenuBar();
        Menu menuFile = new Menu("File");
        MenuItem itemNew = new MenuItem("New");
        MenuItem itemSave = new MenuItem("Save");
        MenuItem itemExit = new MenuItem("Exit");
        menuFile.getItems().addAll(itemNew, itemSave, itemExit);

        Menu menuEdit = new Menu("Edit");
        Menu menuHelp = new Menu("Help");
        menuBar.getMenus().addAll(menuFile, menuEdit, menuHelp);

        Label lblJudul = new Label("FORM PENILAIAN MATAKULIAH PBO");
        lblJudul.setFont(Font.font("System", FontWeight.BOLD, 20));
        HBox boxJudul = new HBox(lblJudul);
        boxJudul.setAlignment(Pos.CENTER);
        boxJudul.setPadding(new Insets(12, 0, 12, 0));

        TextField txtNpm = new TextField();
        TextField txtNama = new TextField();

        ToggleGroup groupNilai = new ToggleGroup();
        String[] daftarHuruf = {"A", "B", "C", "D", "E", "F"};
        HBox boxNilai = new HBox(12);
        for (String huruf : daftarHuruf) {
            RadioButton rb = new RadioButton(huruf);
            rb.setToggleGroup(groupNilai);
            if (huruf.equals("A")) {
                rb.setSelected(true);
            }
            boxNilai.getChildren().add(rb);
        }

        Button btnSave = new Button("Save");
        btnSave.setPrefWidth(85);
        Button btnDelete = new Button("Delete");
        btnDelete.setPrefWidth(85);
        Button btnClear = new Button("Clear");
        btnClear.setPrefWidth(85);
        HBox boxAksi = new HBox(12, btnSave, btnDelete, btnClear);
        boxAksi.setAlignment(Pos.CENTER);
        boxAksi.setPadding(new Insets(10, 0, 0, 0));

        VBox isiForm = new VBox(10,
            new Label("NPM"), txtNpm,
            new Label("Nama"), txtNama,
            new Label("Nilai"), boxNilai,
            boxAksi
        );
        isiForm.setPadding(new Insets(12));

        TitledPane panelForm = new TitledPane("Form Mahasiswa", isiForm);
        panelForm.setCollapsible(false);
        panelForm.setPrefWidth(340);
        panelForm.setMaxHeight(Double.MAX_VALUE);

        TableView<Mahasiswa> tabel = new TableView<>(dataNilai);
        TableColumn<Mahasiswa, String> colNpm = new TableColumn<>("NPM");
        colNpm.setCellValueFactory(cell -> cell.getValue().npm);
        colNpm.setPrefWidth(100);

        TableColumn<Mahasiswa, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(cell -> cell.getValue().nama);
        colNama.setPrefWidth(220);

        TableColumn<Mahasiswa, String> colNilai = new TableColumn<>("Nilai");
        colNilai.setCellValueFactory(cell -> cell.getValue().nilai);
        colNilai.setPrefWidth(65);

        tabel.getColumns().addAll(colNpm, colNama, colNilai);
        HBox.setHgrow(tabel, Priority.ALWAYS);

        Runnable bersihkanForm = () -> {
            txtNpm.clear();
            txtNama.clear();
            ((RadioButton) boxNilai.getChildren().get(0)).setSelected(true);
            tabel.getSelectionModel().clearSelection();
        };

        Runnable simpanData = () -> {
            String npm = txtNpm.getText().trim();
            String nama = txtNama.getText().trim().toUpperCase();
            RadioButton terpilih = (RadioButton) groupNilai.getSelectedToggle();
            String nilai = terpilih != null ? terpilih.getText() : "A";

            if (npm.isEmpty() || nama.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Input Kosong", "NPM dan Nama mahasiswa wajib diisi.");
                return;
            }

            Mahasiswa dipilih = tabel.getSelectionModel().getSelectedItem();
            if (dipilih != null) {
                dipilih.setNpm(npm);
                dipilih.setNama(nama);
                dipilih.setNilai(nilai);
                tabel.refresh();
            } else {
                dataNilai.add(new Mahasiswa(npm, nama, nilai));
            }
            bersihkanForm.run();
        };

        tabel.getSelectionModel().selectedItemProperty().addListener((obs, lama, baru) -> {
            if (baru != null) {
                txtNpm.setText(baru.getNpm());
                txtNama.setText(baru.getNama());
                for (javafx.scene.Node node : boxNilai.getChildren()) {
                    RadioButton rb = (RadioButton) node;
                    if (rb.getText().equals(baru.getNilai())) {
                        rb.setSelected(true);
                        break;
                    }
                }
            }
        });

        btnSave.setOnAction(e -> simpanData.run());
        itemSave.setOnAction(e -> simpanData.run());
        btnClear.setOnAction(e -> bersihkanForm.run());
        itemNew.setOnAction(e -> bersihkanForm.run());

        btnDelete.setOnAction(e -> {
            Mahasiswa dipilih = tabel.getSelectionModel().getSelectedItem();
            if (dipilih != null) {
                dataNilai.remove(dipilih);
                bersihkanForm.run();
            } else {
                tampilkanAlert(Alert.AlertType.WARNING, "Pilih Data", "Klik baris mahasiswa pada tabel yang ingin dihapus.");
            }
        });

        itemExit.setOnAction(e -> Platform.exit());

        HBox kontenUtama = new HBox(12, panelForm, tabel);
        kontenUtama.setPadding(new Insets(0, 15, 15, 15));
        VBox.setVgrow(kontenUtama, Priority.ALWAYS);

        VBox bagianAtas = new VBox(menuBar, boxJudul);

        BorderPane root = new BorderPane();
        root.setTop(bagianAtas);
        root.setCenter(kontenUtama);

        primaryStage.setTitle("Latihan 05");
        primaryStage.setScene(new Scene(root, 780, 450));
        primaryStage.centerOnScreen();
    }

    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}