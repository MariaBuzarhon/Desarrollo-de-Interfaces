package org.example.tema0;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;


public class T1_8_AnchorPane_2 extends Application {


    public static void main(String[] args) {
        launch(args);
    }


    @Override
    public void start(Stage Stage) {
        AnchorPane anchorPane = new AnchorPane();
        Button button1 = new Button("Button1");
        Button button2 = new Button("Button2");
        Button button3 = new Button("Button3");
        Button button4 = new Button("Button4");
        Button button5 = new Button("Button5");
        anchorPane.getChildren().addAll(button1, button5, button4, button3, button2);

        button1.setId("button1");
        button2.setId("button2");
        button3.setId("button3");

        button1.setText("button1");
        button2.setText("button2");
        button3.setText("button3");

        anchorPane.setTopAnchor(button1, 20.0);
        anchorPane.setRightAnchor(button1, 50.0);
        anchorPane.setLeftAnchor(button1,50.00);
        anchorPane.setBottomAnchor(button1, 440.0);

        anchorPane.setTopAnchor(button2, 20.0);
        anchorPane.setRightAnchor(button2, 340.0);
        anchorPane.setLeftAnchor(button2,100.00);
        anchorPane.setBottomAnchor(button2, 450.0);

        anchorPane.setTopAnchor(button4, 40.0);
        anchorPane.setRightAnchor(button4, 120.0);
        anchorPane.setLeftAnchor(button4,120.00);
        anchorPane.setBottomAnchor(button4, 40.0);

        anchorPane.setTopAnchor(button3, 390.0);
        anchorPane.setRightAnchor(button3, 150.0);
        anchorPane.setLeftAnchor(button3,150.00);
        anchorPane.setBottomAnchor(button3, 80.0);

        Scene scene = new Scene(anchorPane, 500, 500);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.show();
        }
}