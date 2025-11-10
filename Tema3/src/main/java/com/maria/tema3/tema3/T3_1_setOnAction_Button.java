package com.maria.tema3.tema3;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T3_1_setOnAction_Button extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Button button  = new Button("¡Púlsame!");
        Label label = new Label();

        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        vBox.getChildren().addAll(button, label);
        Scene scene = new Scene(vBox, 300, 300);
        primaryStage.setScene(scene);
        primaryStage.show();

        /*
        Button.setOnAction(newEventHandler<actionevent>(){
        @override
        public void handle(Actionevent event)
        sout
        }
         */

        button.setOnAction(e -> label.setText("¡Has pulsado el botón!"));
    }
}
