package com.maria.tema3.tema3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.*;

public class T3_5_setOnMouse_CheckBox_Pizza extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        TextField textField = new TextField("0");

        int[] precios = {1, 2, 3, 4, 5, 6,Integer.parseInt(textField.getText())};
        CheckBox checkbox1 = new CheckBox("Extra Cheese: $" +  precios[0]);
        CheckBox checkbox2 = new CheckBox("Pepperoni: $" +   precios[1]);
        CheckBox checkbox3 = new CheckBox("Sausage: $" +  precios[2]);
        CheckBox checkbox4 = new CheckBox("Green Pepper: $" +  precios[3]);
        CheckBox checkbox5 = new CheckBox("Onion: $" +  precios[4]);
        CheckBox checkbox6 = new CheckBox("Anchovies: $" +  precios[5]);
        textField.setMaxWidth(40);
        CheckBox checkboxTips = new CheckBox("Tip: $");
        textField.setEditable(false);
        textField.setDisable(true);
        CheckBox[] checkBoxes = {checkbox1, checkbox2, checkbox3, checkbox4, checkbox5,  checkbox6, checkboxTips};


        checkboxTips.setOnAction(e -> {
            if(checkboxTips.isSelected())
            {
                textField.setDisable(false);
                textField.setEditable(true);
            }
            else {
                textField.setDisable(true);
                textField.setEditable(false);
            }
        });


        HBox hboxTip = new HBox(5);
        hboxTip.getChildren().addAll(checkboxTips, textField);
        hboxTip.setAlignment(Pos.CENTER_LEFT);


        Button button = new Button("Pizza Price Calculator");
        Label label = new Label("Pizza Cost: $10.00");

        VBox vbox = new VBox();
        vbox.getChildren().addAll(checkbox1, checkbox2, checkbox3);
        Button buttonOrder = new Button("Order it!");


        VBox vbox2 = new VBox();
        vbox2.getChildren().addAll(checkbox4, checkbox5, checkbox6, hboxTip, button, label, buttonOrder);

        BorderPane borderPane = new BorderPane();

        VBox vbox3 = new VBox();
        vbox3.setAlignment(Pos.CENTER);
        vbox3.setSpacing(20);
        vbox3.getChildren().addAll(label, buttonOrder);
        vbox3.setPadding(new Insets(20));

        borderPane.setLeft(vbox);
        borderPane.setRight(vbox2);
        borderPane.setBottom(vbox3);
        borderPane.setCenter(button);


        buttonOrder.setOnAction(e -> {
            Label confirmLabel1 = new Label("Order Received!");
            Label confirmLabel2 = new Label("Your pizza will arrive in 30–45 minutes.");
            confirmLabel1.setStyle("-fx-font-size: 22px; -fx-font-family: 'Arial Black'; -fx-text-fill: white;");
            confirmLabel2.setStyle("-fx-font-size: 18px; -fx-font-family: 'Arial'; -fx-text-fill: white;");

            Button buttonreturn = new Button("Return");

            VBox vBoxConfirm = new VBox(10);
            vBoxConfirm.setAlignment(Pos.CENTER);
            vBoxConfirm.getChildren().addAll(confirmLabel1, confirmLabel2, buttonreturn);

            StackPane confirmPane = new StackPane(vBoxConfirm);
            confirmPane.setAlignment(Pos.CENTER);
            confirmPane.setPadding(new Insets(20));
            confirmPane.setStyle("-fx-background-color: #785a7a;");

            borderPane.setLeft(null);
            borderPane.setRight(null);
            borderPane.setBottom(null);
            borderPane.setCenter(confirmPane);

            buttonreturn.setOnAction(ee -> {
                borderPane.setLeft(vbox);
                borderPane.setRight(vbox2);
                borderPane.setBottom(vbox3);
                borderPane.setCenter(button);
            });
        });

        label.setStyle("-fx-font-size: 20px; -fx-font-family: 'Times New Roman'");

        BorderPane.setAlignment(label, Pos.CENTER);
        button.setOnAction(e -> {
            int precioBase = 10;
            for (int i = 0; i < precios.length; i++) {
                if (checkBoxes[i].isSelected()) {
                    precioBase += precios[i];
                    precios[6] = Integer.parseInt(textField.getText());
                }
            }
            label.setText("Pizza Price: $" + precioBase);
        });

        borderPane.setPadding(new Insets(20, 0, 0, 0));
        borderPane.setStyle("-fx-background-color: #d7bed9;");
        Scene scene = new Scene(borderPane, 500, 250);
        primaryStage.setScene(scene);
        primaryStage.setTitle("T3_5_SetOnMouse_CheckBox_Pizza");
        primaryStage.show();
    }
}
