package org.example.tema0;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class T1_6_BorderPane_2_0 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Label label1 = new Label("TOP");
        Label label2 = new Label("LEFT");
        Label label3 = new Label("CENTER");
        Label label4 = new Label("RIGHT");
        Label label5 = new Label("BOTTOM");

        label1.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label2.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label3.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label4.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label5.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        label1.setAlignment(Pos.CENTER);
        label2.setAlignment(Pos.CENTER);
        label3.setAlignment(Pos.CENTER);
        label4.setAlignment(Pos.CENTER);
        label5.setAlignment(Pos.CENTER);

        label1.setStyle("-fx-background-color: #ffff00");
        label2.setStyle("-fx-background-color: #ef59ab");
        label3.setStyle("-fx-background-color: #556eef");
        label4.setStyle("-fx-background-color: #60e772");
        label5.setStyle("-fx-background-color: #ff7f24");

        label1.setId("label1");
        label2.setFont(Font.font("Cambria"));

        BorderPane borderPane = new BorderPane();
        borderPane.setTop(label1);
        borderPane.setLeft(label2);
        borderPane.setCenter(label3);
        borderPane.setRight(label4);
        borderPane.setBottom(label5);

        Scene scene = new Scene(borderPane, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("BorderPane");
        primaryStage.show();
    }
}
