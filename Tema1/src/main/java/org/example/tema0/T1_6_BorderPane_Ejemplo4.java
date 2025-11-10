package org.example.tema0;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class T1_6_BorderPane_Ejemplo4 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Label label1 = new Label("Top 1");
        Label label2 = new Label("Top 2");
        Label label3 = new Label("Bottom 1");
        Label label4 = new Label("Bottom 2");
        Label label5 = new Label("Left 1");
        Label label6 = new Label("Left 2");
        Label label7 = new Label("Right 1");
        Label label8 = new Label("Right 2");
        Label label9 = new Label("Center 2");

        BorderPane borderPane = new BorderPane();
        BorderPane borderPane2 = new BorderPane();


        borderPane.setTop(label1);
        borderPane.setBottom(label3);
        borderPane.setLeft(label5);
        borderPane.setRight(label7);
        borderPane.setCenter(borderPane2);

        borderPane2.setTop(label2);
        borderPane2.setBottom(label4);
        borderPane2.setLeft(label6);
        borderPane2.setRight(label8);
        borderPane2.setCenter(label9);

        //Tamaños
        label1.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label2.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label3.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label4.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label5.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label6.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label7.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label8.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label9.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        label1.setMinHeight(100);
        label2.setMinHeight(100);

        label3.setMinHeight(100);
        label4.setMinHeight(100);

        label5.setMinWidth(200);
        label6.setMinWidth(100);
        label6.setMinHeight(200);

        label7.setMinWidth(200);
        label8.setMinWidth(100);
        label8.setMinHeight(200);


        label9.setMinWidth(100);
        label9.setMinHeight(200);


        //Colores
        label1.setStyle("-fx-background-color: #ff9f7a; -fx-alignment: center");
        label1.setFont(Font.font("verdana",  FontWeight.BOLD, 30));
        label2.setStyle("-fx-background-color: #ff9f7a; -fx-alignment: center;");
        label2.setFont(Font.font("verdana",  FontWeight.BOLD, 15));

        label3.setStyle("-fx-background-color: #90ed90; -fx-alignment: center;");
        label3.setFont(Font.font("verdana",  FontWeight.BOLD, 30));
        label4.setStyle("-fx-background-color: #90ed90; -fx-alignment: center;");
        label4.setFont(Font.font("verdana",  FontWeight.BOLD, 15));


        label5.setStyle("-fx-background-color: #ffffe1; -fx-alignment: center;");
        label5.setFont(Font.font("verdana",  FontWeight.BOLD, 30));
        label6.setStyle("-fx-background-color: #ffffe1; -fx-alignment: center;");
        label6.setFont(Font.font("verdana",  FontWeight.BOLD, 15));


        label7.setStyle("-fx-background-color: #aed8e7; -fx-alignment: center;");
        label7.setFont(Font.font("verdana",  FontWeight.BOLD, 30));
        label8.setStyle("-fx-background-color: #aed8e7; -fx-alignment: center;");
        label8.setFont(Font.font("verdana",  FontWeight.BOLD, 15));


        label9.setStyle("-fx-background-color: #ffb6c0; -fx-alignment: center;");
        label9.setFont(Font.font("verdana",  FontWeight.BOLD, 15));



        Scene scene = new Scene(borderPane);

        primaryStage.setScene(scene);
        primaryStage.setTitle("T1.6 BorderPane - Ejemplo4");
        primaryStage.show();

    }
}
