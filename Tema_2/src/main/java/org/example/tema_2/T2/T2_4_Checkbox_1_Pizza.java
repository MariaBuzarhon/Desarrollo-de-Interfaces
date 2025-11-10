package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T2_4_Checkbox_1_Pizza extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        CheckBox checkbox1 = new CheckBox("Extra Cheese");
        CheckBox checkbox2 = new CheckBox("Pepperoni");
        CheckBox checkbox3 = new CheckBox("Sausage");
        CheckBox checkbox4 = new CheckBox("Green Pepper");
        CheckBox checkbox5 = new CheckBox("Onion");
        CheckBox checkbox6 = new CheckBox("Anchovies");


        Button button = new Button("Pizza Price Calculator");
        Label label = new Label("Pizza Cost: $10.00");

        HBox hbox = new HBox(10);

        VBox vbox = new VBox();
        vbox.getChildren().addAll(checkbox1, checkbox2, checkbox3);

        VBox vbox2 = new VBox();
        vbox2.getChildren().addAll(checkbox4, checkbox5, checkbox6);

        BorderPane borderPane = new BorderPane();

        borderPane.setLeft(vbox);
        borderPane.setRight(vbox2);
        borderPane.setBottom(label);
        borderPane.setCenter(button);

        label.setStyle("-fx-font-size: 20px; -fx-font-family: 'Times New Roman'");

        BorderPane.setAlignment(label, Pos.CENTER);

        borderPane.setPadding(new Insets(20, 0, 0, 0));
        borderPane.setStyle("-fx-background-color: #d7bed9;");
        Scene scene = new Scene(borderPane, 500, 250);
        primaryStage.setScene(scene);
        primaryStage.setTitle("T2_4_CheckBox_1");
        primaryStage.show();
    }
}
