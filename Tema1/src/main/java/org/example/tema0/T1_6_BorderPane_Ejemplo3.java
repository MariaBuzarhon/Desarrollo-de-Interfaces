package org.example.tema0;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class T1_6_BorderPane_Ejemplo3 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Button button1 = new Button("Button TOP");
        Button button2 = new Button("Button BOTTOM");
        Button button3 = new Button("Button LEFT");
        Button button4 = new Button("Button RIGHT");
        Button button5 = new Button("Button CENTER");

        BorderPane borderPane = new BorderPane();

        BorderPane.setAlignment(button1, Pos.CENTER);
        BorderPane.setAlignment(button2, Pos.CENTER);
        BorderPane.setAlignment(button3, Pos.CENTER);
        BorderPane.setAlignment(button4, Pos.CENTER);
        BorderPane.setAlignment(button5, Pos.CENTER);

        borderPane.setTop(button1);
        borderPane.setBottom(button2);
        borderPane.setLeft(button3);
        borderPane.setRight(button4);
        borderPane.setCenter(button5);

        button1.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        button2.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        button3.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        button4.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        button5.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        button1.setMinHeight(100);
        button2.setMinHeight(100);

        button3.setMinWidth(100);
        button4.setMinWidth(100);
        Scene scene = new Scene(borderPane, 600, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("T1.6 BorderPane - Ejemplo3");
        primaryStage.show();
    }
}
