module com.simafars {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.simafars to javafx.fxml;
    exports com.simafars;
}
