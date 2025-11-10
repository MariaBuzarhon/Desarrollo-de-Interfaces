package org.example.tema0;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class T1_8_AnchorPane extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Button button = new Button("Button " + 1);
        Button button2 = new Button("Button " + 2);
        Button button3 = new Button("Button " + 3);
        Button button4 = new Button("Button " + 4);

        AnchorPane anchorPane = new AnchorPane();

        anchorPane.getChildren().addAll(button, button2, button3, button4);

        //Esquina superior izquierda
        AnchorPane.setTopAnchor(button, 10.0);
        AnchorPane.setLeftAnchor(button, 10.0);

        //Esquina superior derecha
        AnchorPane.setTopAnchor(button2, 10.0);
        AnchorPane.setRightAnchor(button2, 10.0);

        //Esquina inferior izquierda
        AnchorPane.setBottomAnchor(button3, 10.0);
        AnchorPane.setLeftAnchor(button3, 10.0);

        //Esquina inferior derecha
        AnchorPane.setBottomAnchor(button4, 10.0);
        AnchorPane.setRightAnchor(button4, 10.0);

        Scene scene = new Scene(anchorPane, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Tema 1 - AnchorPane");
        primaryStage.show();
    }
}
