module com.maria.tema3.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.maria.tema3.demo.LOGIN to javafx.fxml, javafx.graphics;
    opens com.maria.tema3.demo to javafx.fxml;
    exports com.maria.tema3.demo;
}
