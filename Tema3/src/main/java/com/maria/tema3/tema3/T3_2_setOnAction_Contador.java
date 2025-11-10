package com.maria.tema3.tema3;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T3_2_setOnAction_Contador extends Application {
    private int i = 0;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Button button = new Button("Incrementar el contador");
        Button button2 = new Button("Reiniciar el contador");
        Label label = new Label("Contador: " + i);

        button.setOnAction(e -> {
        i++;
        label.setText("Contador: " + i);
        });

        button2.setOnAction(e -> {
        i = 0;
        label.setText("Contador: " + i);
        });

        VBox vBox = new VBox(10);
        vBox.setAlignment(Pos.CENTER);
        vBox.getChildren().addAll(label, button, button2);
        Scene scene = new Scene(vBox, 300, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
