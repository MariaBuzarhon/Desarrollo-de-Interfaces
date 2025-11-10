package com.maria.tema3.tema3;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T3_5_setOnAction_CheckBox_1 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        CheckBox checkBox1 = new CheckBox("Opción 1");
        CheckBox checkBox2 = new CheckBox("Opción 2");
        CheckBox checkBox3 = new CheckBox("Opción 3");

        Button button = new Button("Aceptar");
        Label label1 = new Label("Elija sus opciones");
        Label label2 = new Label("¡Sus opciones elegidas aparecerán aquí!");

        button.setOnAction(e -> {
            StringBuilder resultado = new StringBuilder("Usted ha seleccionado: ");

            boolean algunaSeleccionada = false;

            if (checkBox1.isSelected()) {
                resultado.append("\n - ").append(checkBox1.getText());
                algunaSeleccionada = true;
            }
            if (checkBox2.isSelected()) {
                resultado.append("\n - ").append(checkBox2.getText());
                algunaSeleccionada = true;
            }
            if (checkBox3.isSelected()) {
                resultado.append("\n - ").append(checkBox3.getText());
                algunaSeleccionada = true;
            }

            if (!algunaSeleccionada) {
                resultado = new StringBuilder("No ha seleccionado ninguna opción.");
            }

            label2.setText(resultado.toString());
        });

        VBox vBox = new VBox(10);
        vBox.getChildren().addAll(label1, checkBox1, checkBox2, checkBox3, button, label2);
        vBox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vBox, 300, 250);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Ejemplo CheckBox");
        primaryStage.show();
    }
}
