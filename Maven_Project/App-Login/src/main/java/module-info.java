module com.simulate {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.simulate to javafx.fxml;
    exports com.simulate;
}
