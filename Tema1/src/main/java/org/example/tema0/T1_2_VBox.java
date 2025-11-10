package org.example.tema0;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T1_2_VBox extends Application {

    public static void main(String[] args) {
        launch();

    }

    @Override
    public void start(Stage primaryStage) {
        Button button1 = new Button("Este es el primer botón");
        Button button2 = new Button("Este botón va debajo del primero");
        Button button3 = new Button("Botón 3");
        Button button4 = new Button("Jijiji");

        VBox vBox = new VBox();
        vBox.getChildren().addAll(button1, button2, button3, button4);

        Scene scene = new Scene(vBox, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("T1_2_VBox");
        primaryStage.show();
    }
}
