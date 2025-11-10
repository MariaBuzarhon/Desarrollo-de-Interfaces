package org.example.tema0;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class T1_3_StackPane extends Application {

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) {

        Button button1 = new Button("Botón 1 pero está por debajo");
        Button button2 = new Button("Botón 2");

        button1.setPrefHeight(200);
        StackPane stackPane = new StackPane();
        stackPane.getChildren().addAll(button1, button2);

        Scene scene = new Scene(stackPane, 500, 500);
        primaryStage.setScene(scene);

        primaryStage.show();
    }
}
