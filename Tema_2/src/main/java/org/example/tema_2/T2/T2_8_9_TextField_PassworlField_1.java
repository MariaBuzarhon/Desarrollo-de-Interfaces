package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class T2_8_9_TextField_PassworlField_1 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        GridPane gridPane = new GridPane();
        gridPane.setGridLinesVisible(true);

        Label label = new Label("Welcome! Please sign in.");
        label.setFont(Font.font("Arial", 25));

        HBox hBox = new HBox();
        hBox.setSpacing(10);
        hBox.getChildren().add(label);

        gridPane.setHgap(10);
        gridPane.setVgap(10);

        TextField textField = new TextField();
        textField.setPromptText("Ej. maariiia8");
        Label label1 = new Label("Username:");
        PasswordField passwordField = new PasswordField();

        Label label2 = new Label("Password:");
        passwordField.setPromptText("Ej. 123456789");
        passwordField.setText(passwordField.getText());


        CheckBox checkBox = new CheckBox();
        checkBox.setSelected(true);
        checkBox.setText("Show password characters?");
        checkBox.setStyle("-fx-font-size: 12; -fx-font-style: ITALIC");

        Button button = new Button("Sign in");
        button.setDisable(true);
        gridPane.add(hBox,0, 1);
        gridPane.add(textField,0,2);
        gridPane.add(passwordField,0,3);
        gridPane.add(checkBox,0,4);
        gridPane.add(button,0,5);


        Scene scene = new Scene(gridPane, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("T2_8_9_TextField_PasswordField_1");
        primaryStage.show();

    }
}
