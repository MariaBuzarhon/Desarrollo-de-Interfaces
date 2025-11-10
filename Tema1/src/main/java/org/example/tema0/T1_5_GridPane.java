package org.example.tema0;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;



public class T1_5_GridPane extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Button button1 = new Button("Button1");
        Button button2 = new Button("Button2");
        Button button3 = new Button("Button3");
        Button button4 = new Button("Button4");

        GridPane gridPane = new GridPane();

        gridPane.setGridLinesVisible(false);

        gridPane.setHgap(10);
        gridPane.setVgap(10);


        gridPane.add(button1, 0, 0);
        gridPane.add(button2, 1, 1);
        gridPane.add(button3, 2, 2);
        gridPane.add(button4, 3, 1);

        Scene scene = new Scene(gridPane, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.show();


    }
}
