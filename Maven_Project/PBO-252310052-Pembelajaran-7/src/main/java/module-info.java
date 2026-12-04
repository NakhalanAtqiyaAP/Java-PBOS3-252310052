module com.ibik.pbo.Pembelajaran {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.ibik.pbo.Pembelajaran to javafx.fxml;
    exports com.ibik.pbo.Pembelajaran;
}
