package org.example.tema0;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


import javafx.scene.layout.HBox;
import javafx.scene.control.Button;

import java.io.IOException;

public class T1_1_HBox extends Application {
    @Override
    public void start(Stage stage) throws IOException {


        Button button1 = new Button("Este es el botón 1");
        Button button2 = new Button("Botón 2");

        HBox hbox = new HBox();
        hbox.getChildren().addAll(button1, button2);

        Scene scene = new Scene(hbox, 500, 500);

        stage.setScene(scene);
        stage.setTitle("T1_1_HBox");
        stage.show();
        stage.close();

    }

    public static void main(String[] args) {
        launch();
    }
}