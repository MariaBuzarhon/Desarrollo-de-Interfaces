package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class T2_6_ComboBox_1 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

    //Combobox tamaño de la fuente
        ComboBox comboBox1 = new ComboBox();
        comboBox1.setPromptText("Tamaño fuente");
        int in;
        for(in=8;in<33;in++){
            comboBox1.getItems().addAll(in);
        }


    //Combobox colores
        ComboBox<Label> comboBox2 = new ComboBox<>();
        Random rand = new Random();
        comboBox2.setPromptText("Colores");
        for (int i = 0; i < 100; i++) {
            int r = 180 + rand.nextInt(76);
            int g = 180 + rand.nextInt(76);
            int b = 180 + rand.nextInt(76);

            //Convierte los valores RGB a formato hexadecimal con dos dígitos cada uno.
            //%02X significa:
            //- %X: convierte el número a hexadecimal en mayúsculas.
            //- 02: asegura que tenga al menos 2 caracteres, rellenando con ceros si es necesario.
            //Por ejemplo, si r = 5, se convierte en "05" en lugar de "5".
            String hex = String.format("#%02X%02X%02X", r, g, b);

            Label colorLabel = new Label(); //Label vacío
            colorLabel.setMinSize(100, 20); //Tamaño visible
            colorLabel.setStyle("-fx-background-color: " + hex + ";");

            comboBox2.getItems().add(colorLabel);
        }

    //Combobox fuentes
        //Esto va a hacer que el ComboBox solo acepte objetos de tipo 'label'
        ComboBox<Label> comboBox3 = new ComboBox<>();
        comboBox3.setPromptText("Fuentes");
        //Array con las fuentes:
        String[] fuentes = {"Cambria", "Verdana", "Garamond", "Times New Roman", "Courier New",
                "Georgia", "Comic Sans MS", "Roboto", "Impact"
        };
        for(String fuente : fuentes) {
            Label label = new Label(fuente);
            label.setFont(new Font(fuente, 12));
            comboBox3.getItems().add(label);
        }
        //Otra forma de hacer esto sería -> comboBox.getItems().addAll(Font.getFamilies());
        /*
        Otra forma de hacer esto sería ->
        String[] fuenteNombre = {"Cambria", "Verdana", "Garamond", "Times New Roman", "Courier New",
                "Georgia", "Comic Sans MS", "Roboto", "Impact"};
           for(int i = 0 ; i < fuenteNombre : i++){
                Label label = new Label(fuenteNombre[i]);
                label.setFont(newFont(fuenteNombre[i], 12));
                combobox3.getItems().add(label).

           }
         */

        HBox hbox = new HBox(10);
        hbox.getChildren().addAll(comboBox1, comboBox2,  comboBox3);
        Scene scene = new Scene(hbox, 500, 500);
        stage.setScene(scene);
        stage.show();
        stage.setTitle("T2_6_ComboBox_1");

    }
}
