package org.example.tema0;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class T1_4_FlowPane extends Application {

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) {

        FlowPane flowPane = new FlowPane();
        FlowPane flowPane1 = new FlowPane();
        FlowPane flowPane2 = new FlowPane();

        Button[] buttons = new Button[10];
        for( int i = 0 ; i < buttons.length ; i++){
        buttons[i] = new Button("Button"+i);
        }

        flowPane2.getChildren().addAll(buttons);



//        for(int i = 1; i < 21; i++){
//        Button button = new Button("Botón " + i);
//            flowPane1.getChildren().add(button);
//            button.setId("Botón_" + i);
//        }
//
//        Button button11 = (Button) flowPane1.lookup("#button11");
//        button11.setText("Holi");



//        for(int i = 1; i < 21; i++){
//        Button button = new Button("Botón " + i);
//            flowPane.getChildren().add(button);
//        }
//
//        Button button11 = (Button) flowPane.getChildren().get(10);
//        button11.setText("Holi");



        Scene scene = new Scene(flowPane2, 500, 500);

        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
