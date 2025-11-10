package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class T2_4_CheckBox_0 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        CheckBox checkbox1 = new CheckBox("Option 1");
        CheckBox checkbox2 = new CheckBox("Option 2");


        HBox hbox = new HBox(10);
        hbox.getChildren().addAll(checkbox1, checkbox2);


        Scene scene = new Scene(hbox, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("JavaFX CheckBox Example");
        primaryStage.show();
    }
}