package com.maria.tema3.tema3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T3_4_setOnAction_RadioButton extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        RadioButton radioButton1 = new RadioButton("Option 1");
        RadioButton radioButton2 = new RadioButton("Option 2");
        ToggleGroup toggleGroup = new ToggleGroup();
        radioButton1.setToggleGroup(toggleGroup);
        radioButton2.setToggleGroup(toggleGroup);

        Button button = new Button("Submit");

        Label label = new Label("¡Your selected option will appear here!");

        button.setOnAction(e -> {
                if (radioButton1.isSelected()) {
                    label.setText("Option selected: " + radioButton1.getText());
                } else if (radioButton2.isSelected()) {
                    label.setText("Option selected: " + radioButton2.getText());
                } else {
                    label.setText("Option NOT selected!");
                }
            });



        VBox vBox = new VBox(5);
        vBox.getChildren().addAll(radioButton1, radioButton2,  button, label);
        Scene scene = new Scene(vBox, 300, 300);
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
