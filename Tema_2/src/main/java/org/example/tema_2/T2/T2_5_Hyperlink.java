package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Hyperlink;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T2_5_Hyperlink extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Hyperlink hyperlink1 = new Hyperlink("https://media2.giphy.com/media/v1.Y2lkPTZjMDliOTUyZnFzaDVjcnp1M2R6cDduZmh6amRjenV6M3NrZWx5bHA1N2l1YnVkdSZlcD12MV9naWZzX3NlYXJjaCZjdD1n/I9XrL9Tc1jpe/giphy.gif");

        Hyperlink hyperlink2 = new Hyperlink("https://media3.giphy.com/media/v1.Y2lkPTZjMDliOTUyY2oxMjA5bWtza204bDVqam45OGR2MTQydHNiaXdkbjNhdjk3aWhrbyZlcD12MV9naWZzX3NlYXJjaCZjdD1n/MDJ9IbxxvDUQM/200.gif");
        hyperlink1.setVisited(false);
        hyperlink2.setVisited(true);

        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(hyperlink1,  hyperlink2);
        Scene scene = new Scene(vbox, 500, 500);
        stage.setScene(scene);
        stage.show();
        stage.setTitle("T2_5_Hyperlink");
    }
}

