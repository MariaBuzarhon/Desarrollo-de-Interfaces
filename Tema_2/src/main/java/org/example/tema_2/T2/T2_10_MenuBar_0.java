package org.example.tema_2.T2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class T2_10_MenuBar_0 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        MenuBar menuBar = new MenuBar();
        Menu menu1 = new Menu("menu1");
        Menu menu2 = new Menu("menu2");
        Menu menu3 = new Menu("menu3");

        MenuItem aboutMenuItem = new MenuItem("menu11");
        MenuItem exitMenuItem = new MenuItem("menu12");
        MenuItem aboutMenuItem2 = new MenuItem("menu13");
        Menu menu14 = new Menu("menu14");
        MenuItem menu141 = new MenuItem("menu141");
        MenuItem menu142 = new MenuItem("menu142");
        MenuItem menu143 = new MenuItem("menu143");
        MenuItem menu144 = new MenuItem("menu144");
        SeparatorMenuItem separatorMenuItem = new SeparatorMenuItem();

        menu14.getItems().addAll(menu141,menu142,menu143, menu144);

        menu1.getItems().addAll(aboutMenuItem,exitMenuItem, aboutMenuItem2, menu14);
        menu1.getItems().add(2, separatorMenuItem);
        menu2.setDisable(true);

        menu1.setAccelerator(KeyCombination.keyCombination("Alt + K"));

        Image image = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\ShoyoIcon.jpg");
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(15);
        imageView.setFitHeight(15);
        menu143.setGraphic(imageView);

        menuBar.getMenus().addAll(menu1, menu2, menu3);

        BorderPane borderPane = new BorderPane();
        borderPane.setTop(menuBar);
        Scene scene = new Scene(borderPane,400,400);
        primaryStage.setScene(scene);
        primaryStage.show();


    }
}