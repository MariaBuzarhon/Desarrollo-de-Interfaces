package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class T2_2_Button extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {
       Button button = new Button("Click Me");
       Button button2 = new Button("Click Meeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
       Button button3 = new Button("Click Me, oh, you can't");
       Button botonSubrayado = new Button("Click Mee");

        FileInputStream fis = new FileInputStream("src/main/java/org/example/tema_2/T2/Kageyama.jpeg");
        Image image = new Image(fis);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(75);
        imageView.setFitHeight(50);
        Button button4 = new Button("Click Me", imageView);
        button4.setContentDisplay(ContentDisplay.RIGHT);
        botonSubrayado.setUnderline(true);
       button2.setWrapText(true);
       button3.setDisable(true);



        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(button,button2,button3, button4, botonSubrayado);
        Scene scene = new Scene(vbox, 500, 500);
        primaryStage.setTitle("T2_1_Labels");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
