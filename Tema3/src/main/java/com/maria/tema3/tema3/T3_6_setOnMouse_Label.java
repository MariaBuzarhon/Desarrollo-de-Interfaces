package com.maria.tema3.tema3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;


public class T3_6_setOnMouse_Label extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Label label1 = new Label("Haz click sobre este texto");
        Label label2 = new Label("");

        VBox vBox = new VBox();
        vBox.getChildren().addAll(label1, label2);


        Scene scene = new Scene(vBox, 400, 200);
        primaryStage.setTitle("T3.6 setOnMouse_Label");
        primaryStage.setScene(scene);
        primaryStage.show();

        label1.setOnMouseClicked(e -> {
            label2.setText("¡¡Buena esa crack!!");
        });
        label2.setOnMouseEntered(e -> {
            label1.setStyle("-fx-background-color: red;");
            label2.setFont(new Font(20));
        });
        label2.setOnMouseExited(e -> {
            label2.setFont(new Font(10));
            label1.setStyle("-fx-background-color: green;");

        });
    }
}

