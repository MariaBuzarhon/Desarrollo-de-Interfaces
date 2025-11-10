package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;

import java.io.FileNotFoundException;

public class T2_3_RadioButton extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {

        Label label =  new Label("1000 - 7");
        RadioButton radioButton1 = new RadioButton("993");
        RadioButton radioButton2 = new RadioButton("No sé");
        RadioButton radioButton3 = new RadioButton("994");
        Button button = new Button("Corregir");

        ToggleGroup toggleGroup = new ToggleGroup();
        radioButton1.setToggleGroup(toggleGroup);
        radioButton2.setToggleGroup(toggleGroup);


        VBox vbox = new VBox(10);

        vbox.getChildren().addAll(label, radioButton1, radioButton2, radioButton3, button);
        Scene scene = new Scene(vbox, 500, 500);
        primaryStage.setTitle("T2_1_Labels");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
