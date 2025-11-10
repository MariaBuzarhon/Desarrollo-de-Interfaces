package com.maria.tema3.tema3;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class T3_7_setOnKey_Label extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Label label1 = new Label("Pulsa flecha para abajo");
        StackPane stackPane = new StackPane(label1);
        Scene scene = new Scene(stackPane, 300, 200);

        primaryStage.setTitle("T3.7 setOnKey_Label");
        primaryStage.setScene(scene);
        primaryStage.show();

        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case UP -> {
                    label1.setText("ARRIBA");
                }
                case DOWN -> {
                    label1.setText("ABAJO");
                }
                case LEFT -> {
                    label1.setText("IZQUIERDA");
                }
                case RIGHT -> {
                    label1.setText("DERECHA");
                }
            }
            });
        }

}
