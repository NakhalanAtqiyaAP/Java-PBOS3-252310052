module com.quizmaven {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.quizmaven to javafx.fxml;
    exports com.quizmaven;
}
