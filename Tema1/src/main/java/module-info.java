module org.example.tema0 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.tema0 to javafx.fxml;
    exports org.example.tema0;
}