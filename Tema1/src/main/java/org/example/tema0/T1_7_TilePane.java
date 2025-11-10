package org.example.tema0;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

public class T1_7_TilePane extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        TilePane tilePane = new TilePane();


        for (int i = 0; i < 20; i++) {
            Button button = new Button("Button " + i);
            tilePane.getChildren().add(button);
        }

        //alinea los nodos dentro de cada “tile” al borde superior izquierdo.
        tilePane.setTileAlignment(Pos.TOP_LEFT);

        tilePane.setHgap(10);
        tilePane.setVgap(10);

        Scene scene = new Scene(tilePane, 300, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Ejemplo TilePane");
        primaryStage.show();
    }
}
