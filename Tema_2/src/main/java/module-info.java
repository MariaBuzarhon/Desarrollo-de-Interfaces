module org.example.tema_2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;


    opens org.example.tema_2 to javafx.fxml;
    exports org.example.tema_2;
    exports org.example.tema_2.T2;
    opens org.example.tema_2.T2 to javafx.fxml;
    exports org.example.tema_2.T2.Interfaz_IntelliJ;
    opens org.example.tema_2.T2.Interfaz_IntelliJ to javafx.fxml;
}