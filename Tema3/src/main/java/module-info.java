module com.maria.tema3.tema3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;


    opens com.maria.tema3.tema3 to javafx.fxml;
    exports com.maria.tema3.tema3;
}