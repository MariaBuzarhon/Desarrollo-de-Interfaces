package com.maria.tema3.tema3;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T3_3_setOnAction_TextField extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Label label = new Label("Write your name:");
        TextField textField = new TextField("");
        Button button = new Button("¡Click Me!");
        textField.setMaxWidth(100);
        Label label1 = new Label("Your message will appear here");

        button.setOnAction(e ->
        label1.setText("Hello " + textField.getText())

        );
        VBox vBox = new VBox(10);
        vBox.getChildren().addAll(label, textField, button, label1);
        vBox.setAlignment(Pos.CENTER);
        Scene scene = new Scene(vBox, 300, 300);
        primaryStage.setScene(scene);

        primaryStage.show();


    }
}
