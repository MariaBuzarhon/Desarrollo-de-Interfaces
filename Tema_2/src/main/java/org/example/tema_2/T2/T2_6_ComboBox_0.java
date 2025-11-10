package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class T2_6_ComboBox_0 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        ComboBox comboBox1 = new ComboBox();
        comboBox1.setPromptText("Colores");
        comboBox1.getItems().addAll(
                "Rojo", "Rosa", "Naranja", "Amarillo",
                "Verde", "Azul", "Morado",
                "Marrón", "Gris", "Negro", "Blanco"
        );

        ComboBox comboBox2 = new ComboBox();
        comboBox2.setPromptText("Hola");

        Label label1 = new Label("Esto es una opción");
        label1 .setStyle("-fx-background-color: YELLOW;");
        Label label2 = new Label("Esto es otra opción");
        label2.setStyle("-fx-font-size: 20 px;");
        Label label3 = new Label("Esto es una otra opción");
        label3.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 15));
        Label label4 = new Label("Esto es otra una opción");

        comboBox2.getItems().addAll(label1, label2, label3, label4);


        HBox hbox = new HBox(10);
        hbox.getChildren().addAll(comboBox1, comboBox2);
        Scene scene = new Scene(hbox, 500, 500);
        stage.setScene(scene);
        stage.show();
        stage.setTitle("T2_5_Hyperlink");

    }
}
