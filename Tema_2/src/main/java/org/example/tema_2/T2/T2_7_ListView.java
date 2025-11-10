package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class T2_7_ListView extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        ListView listView = new ListView();
        listView.getItems().addAll(
                "Zeus",
                "Hera",
                "Poseidón",
                "Deméter",
                "Atenea",
                "Apolo",
                "Artemisa",
                "Ares",
                "Afrodita",
                "Hermes",
                "Hestia",
                "Dionisio",
                "Hades"
        );
        listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        //listView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE); Con esto por mucho que le des a control y ratón no selecciona varios.



        Pane pane = new Pane();
        pane.getChildren().add(listView);
        Scene scene = new Scene(pane);
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
