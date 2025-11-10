package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.DatePicker;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class T2_11_DatePicker extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

    DatePicker datePicker = new DatePicker();
    ColorPicker colorPicker = new ColorPicker();


    HBox hBox = new HBox();
    hBox.getChildren().addAll(datePicker, colorPicker);
    hBox.setSpacing(10);
    Scene scene = new Scene(hBox, 300,300);
    primaryStage.setScene(scene);
    primaryStage.show();

    }
}
