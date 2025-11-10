package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.stage.Stage;

public class T2_8_9_Textfiel_PasswordField_Final extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        GridPane gridPane = new GridPane();
        gridPane.setVgap(20);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));
        gridPane.setAlignment(Pos.TOP_CENTER);
        gridPane.setGridLinesVisible(false);

        Label titleLabel = new Label("Welcome! Please sign in.");
        titleLabel.setFont(Font.font("Arial", 20));
        HBox titleBox = new HBox(titleLabel);
        titleBox.setAlignment(Pos.CENTER);
        gridPane.add(titleBox, 0, 1, 2, 1);

        Label userLabel = new Label("Username:");
        TextField usernameField = new TextField();
        userLabel.setFont(Font.font("Calibri", 15));
        usernameField.setPrefWidth(180);
        gridPane.add(userLabel, 0, 2);
        gridPane.add(usernameField, 1, 2);

        Label passLabel = new Label("Password:");
        passLabel.setFont(Font.font("Calibri", 15));

        PasswordField passwordField = new PasswordField();
        passwordField.setPrefWidth(180);

        gridPane.add(passLabel, 0, 3);
        gridPane.add(passwordField, 1, 3);

        Label showLabel = new Label("Show password characters?");
        showLabel.setFont(Font.font("Arial", FontPosture.ITALIC, 12));
        CheckBox showPasswordCheckBox = new CheckBox();
        HBox showBox = new HBox(10, showLabel, showPasswordCheckBox);
        showBox.setAlignment(Pos.CENTER_LEFT);
        gridPane.add(showBox, 1, 4);

        Button signInButton = new Button("Sign In");
        signInButton.setDisable(true);
        signInButton.setPrefWidth(65);
        signInButton.setPrefHeight(15);


        HBox buttonBox = new HBox(signInButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        gridPane.add(buttonBox, 1, 5);


        Scene scene = new Scene(gridPane, 310, 280);
        primaryStage.setTitle("Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}