package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class T2_8_9_TextField_PassworlField_0 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        TextField tf = new TextField();
        PasswordField pf = new PasswordField();

        tf.setPromptText("Username: ");
        pf.setPromptText("Password: ");

        VBox vBox = new VBox();
        vBox.getChildren().addAll(tf, pf);
        Scene scene = new Scene(vBox, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setTitle("T2_8_9_TextField_PasswordField_0");

    }
}
