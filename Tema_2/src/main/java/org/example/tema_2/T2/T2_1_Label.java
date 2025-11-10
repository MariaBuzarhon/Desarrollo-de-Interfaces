package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class T2_1_Label extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {

        Label label1 = new Label("Holi");
        Label label2 = new Label("Soy rosa <3");
        Label label3 = new Label("Mi fondo es amarillo");
        Label label4 = new Label("Times New Roman y Cursiva");
        Label label5 = new Label("Mi fondo es azul y soy más grande");


        label2.setTextFill(Color.MAGENTA);
        label3.setStyle("-fx-background-color: yellow;");
        label4.setFont(new Font("Times New Roman", 16));
        label5.setMinSize(300, 50);
        label5.setStyle("-fx-background-color: lightblue;");

        FileInputStream fis = new FileInputStream("src/main/java/org/example/tema_2/T2/ShoyoIcon.jpg");
        Image image = new Image(fis);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(75);
        imageView.setFitHeight(70);
        Label labelFoto = new Label("Imagen: ", imageView);
        labelFoto.setContentDisplay(ContentDisplay.RIGHT);


        VBox vbox = new VBox();
        vbox.getChildren().addAll(label1,label2,label3, label4, label5, labelFoto);
        Scene scene = new Scene(vbox, 500, 500);
        primaryStage.setTitle("T2_1_Labels");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
