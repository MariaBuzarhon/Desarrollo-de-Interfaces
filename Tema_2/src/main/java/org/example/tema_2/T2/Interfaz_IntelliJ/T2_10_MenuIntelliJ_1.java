package org.example.tema_2.T2.Interfaz_IntelliJ;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;


public class T2_10_MenuIntelliJ_1 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
    //Barra del menú
    MenuBar menuBar = new MenuBar();
    Menu file = new Menu("File");
    //desplegable New
    Menu menuFile1 = new Menu("New");
        MenuItem menuNew1 = new MenuItem("Project");
        MenuItem menuNew2 = new MenuItem("Project from Existing Sources...");
        MenuItem menuNew3 = new MenuItem("Project from Version Control...");
        SeparatorMenuItem separatorMenuNew = new SeparatorMenuItem();
        MenuItem menuNew4 = new MenuItem("Module");
        MenuItem menuNew5 = new MenuItem("Module from Existing Sources...");


        SeparatorMenuItem separatorMenuNew2 = new SeparatorMenuItem();

        MenuItem menuNew6 = new MenuItem("Java Class");
            Image imageJavaClass = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\java.png");

            ImageView imageViewNew6 = new ImageView(imageJavaClass);
            imageViewNew6.setFitHeight(15);
            imageViewNew6.setFitWidth(15);
            menuNew6.setGraphic(imageViewNew6);

        MenuItem menuNew7 = new MenuItem("Kotlin Class/File");
            Image imageKotlin = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\kotlin.png");
            ImageView imageViewNew7 = new ImageView(imageKotlin);
            imageViewNew7.setFitHeight(15);
            imageViewNew7.setFitWidth(15);
            menuNew7.setGraphic(imageViewNew7);


        MenuItem menuNew8 = new MenuItem("File");
            Image imageFile = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\anyType.png");
            ImageView imageViewNew8 = new ImageView(imageFile);
            imageViewNew8.setFitHeight(15);
            imageViewNew8.setFitWidth(15);
            menuNew8.setGraphic(imageViewNew8);


        MenuItem menuNew9 = new MenuItem("Package");
        Image imagePackage = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\package.png");
            ImageView imageViewNew9 = new ImageView(imagePackage);
            imageViewNew9.setFitHeight(15);
            imageViewNew9.setFitWidth(15);
            menuNew9.setGraphic(imageViewNew9);


        MenuItem menuNew10 = new MenuItem("FXML File");
        Image imagefxmlFile = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\xml.png");
            ImageView imageViewNew10 = new ImageView(imagefxmlFile);
            imageViewNew10.setFitHeight(15);
            imageViewNew10.setFitWidth(15);
            menuNew10.setGraphic(imageViewNew10);


        MenuItem menuNew11 = new MenuItem("JavaFX Application");
        Image imageJavaFX = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\java.png");
            ImageView imageViewNew11 = new ImageView(imageJavaFX);
            imageViewNew11.setFitHeight(15);
            imageViewNew11.setFitWidth(15);
            menuNew11.setGraphic(imageViewNew11);


        MenuItem menuNew12 = new MenuItem("package-info.java");
        Image imagePackageInfoJava = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\package.png");
            ImageView imageViewNew12 = new ImageView(imagePackageInfoJava);
            imageViewNew12.setFitHeight(15);
            imageViewNew12.setFitWidth(15);
            menuNew12.setGraphic(imageViewNew12);



        MenuItem menuNew13 = new MenuItem("module-info.java");
        Image imagePackageInfoJavaDisabled = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\package.png");
            ImageView imageViewNew13 = new ImageView(imagePackageInfoJavaDisabled);
        imageViewNew13.setFitHeight(15);
        imageViewNew13.setFitWidth(15);
            menuNew13.setGraphic(imageViewNew13);
        menuNew13.setDisable(true);

        SeparatorMenuItem separatorMenuNew11 = new SeparatorMenuItem();

        MenuItem menuNew14 = new MenuItem("Kotlin Notebook");
        Image imageKotlinNotebook = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\jupyterNotebook@24x24.png");
            ImageView imageViewNew14 = new ImageView(imageKotlinNotebook);
        imageViewNew14.setFitHeight(15);
        imageViewNew14.setFitWidth(15);
            menuNew14.setGraphic(imageViewNew14);

        MenuItem menuNew15 = new MenuItem("Resource Bundle");
        Image imageResourceBoundle = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\resourceBundle.png");
            ImageView imageViewNew15 = new ImageView(imageResourceBoundle);
        imageViewNew15.setFitHeight(15);
        imageViewNew15.setFitWidth(15);
            menuNew15.setGraphic(imageViewNew15);

        MenuItem menuNew16 = new MenuItem("Change File Icon");
        Image imageChangeFileIcon = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\changes.png");
            ImageView imageViewNew16 = new ImageView(imageChangeFileIcon);
        imageViewNew16.setFitHeight(15);
        imageViewNew16.setFitWidth(15);
            menuNew16.setGraphic(imageViewNew16);


        menuFile1.getItems().addAll(
                menuNew1, menuNew2, menuNew3, separatorMenuNew,
                menuNew4, menuNew5, separatorMenuNew2,
                menuNew6, menuNew7, menuNew8, menuNew9, menuNew10, menuNew11, menuNew12,
                menuNew13,
                separatorMenuNew11, menuNew14, menuNew15, menuNew16
        );
//FIN DESPLEGABLE MENÚ NEW


    MenuItem menuFile2 = new MenuItem("Open");
        Image imageOpen = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\open (1).png");

        ImageView imageViewOOpen = new ImageView(imageOpen);
        imageViewOOpen.setFitHeight(15);
        imageViewOOpen.setFitWidth(15);
        menuFile2.setGraphic(imageViewOOpen);

    Menu menuFile3 = new Menu("Recent Projects");
        MenuItem menurecent1 = new MenuItem("gestionSax");
        MenuItem menurecent2 = new MenuItem("Hilos");
        MenuItem menurecent3 = new MenuItem("Pipeline");
        menuFile3.getItems().addAll(menurecent1, menurecent2, menurecent3);

    MenuItem menuFile4 = new MenuItem("Close Project");
    SeparatorMenuItem separatorMenuItem = new SeparatorMenuItem();
    MenuItem menuFile5 = new MenuItem("Remote Development...");
    SeparatorMenuItem separatorMenuItem2 = new SeparatorMenuItem();
    MenuItem menuFile6 = new MenuItem("Settings");

    Image imagenSettings = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\inlaySettings.png");

        ImageView imageViewSettings = new ImageView(imagenSettings);
        imageViewSettings.setFitHeight(15);
        imageViewSettings.setFitWidth(15);
        menuFile6.setGraphic(imageViewSettings);


    MenuItem menuFile7 = new MenuItem("Project Structure...");
        Image proyectStructure = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\projectStructure.png");

        ImageView imageViewstructure = new ImageView(proyectStructure);
        imageViewstructure.setFitHeight(15);
        imageViewstructure.setFitWidth(15);
        menuFile7.setGraphic(imageViewstructure);

    //Desplegable File Properties:
    Menu menuFile8 = new Menu("File Properties ");
        MenuItem menuPpties1 = new MenuItem("File Encoding");
        MenuItem menuPpties2 = new MenuItem("Remove BOM");
        menuPpties2.setDisable(true);
        MenuItem menuPpties3 = new MenuItem("Add BOM");
        MenuItem menuPpties4 = new MenuItem("Associate with File Type...");
        MenuItem menuPpties5 = new MenuItem("Make file read-only");
        Menu menuPpties6 = new Menu("Line Separators");
        MenuItem menuPptiesSeparators = new MenuItem("CRLF - Windows (\r\n)");
        menuPptiesSeparators.setDisable(true);
        MenuItem menuPptiesSeparators2 = new MenuItem("LF - Unix and macOS (\n)");
        MenuItem menuPptiesSeparators3 = new MenuItem("CR - Classic Mac OS (\r)");
        menuPpties6.getItems().addAll(menuPptiesSeparators, menuPptiesSeparators2, menuPptiesSeparators3);

        menuFile8.getItems().addAll(
                             menuPpties1, menuPpties2, menuPpties3,
                             menuPpties4, menuPpties5, menuPpties6
                            );

    SeparatorMenuItem separatorMenuItem3 = new SeparatorMenuItem();

    Menu menuFile9 = new Menu("Local History");
        MenuItem menuHistory1 = new MenuItem("Show History...");
        SeparatorMenuItem separatorHistory = new SeparatorMenuItem();
        MenuItem menuHistory2 = new MenuItem("Show Project History");
        MenuItem menuHistory3 = new MenuItem("Recent Changes ");
        MenuItem menuHistory4 = new MenuItem("Put Label...");
        menuFile9.getItems().addAll(menuHistory1, separatorHistory, menuHistory2, menuHistory3,  menuHistory4);

    SeparatorMenuItem separatorMenuItem4 = new SeparatorMenuItem();
    MenuItem menuFile10 = new MenuItem("Save All");
        Image imagenSave = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\inlaySettings.png");
        ImageView imageViewSave = new ImageView(imagenSave);
        imageViewSave.setFitHeight(15);
        imageViewSave.setFitWidth(15);
        menuFile10.setGraphic(imageViewSave);



    MenuItem menuFile11 = new MenuItem("Reload All from Disk");
        Image imagenReload = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\settingSync.png");
        ImageView imageViewReload = new ImageView(imagenReload);
        imageViewReload.setFitHeight(15);
        imageViewReload.setFitWidth(15);
        menuFile11.setGraphic(imageViewReload);

    MenuItem menuFile12 = new MenuItem("Repair IDE");
    MenuItem menuFile13 = new MenuItem("Invalidate Caches...");
    MenuItem menuFile14 = new SeparatorMenuItem();
    Menu menuFile15 = new Menu("Manage IDE Settings");
        MenuItem settings1 = new MenuItem("Import Settings...");
        MenuItem settings2 = new MenuItem("Export Settings...");
        SeparatorMenuItem menuSettings = new SeparatorMenuItem();
        MenuItem settings3 = new MenuItem("Restore Default Settings...");
        MenuItem settings4 = new MenuItem("Backup and Sync...");
        menuFile15.getItems().addAll(settings1, settings2, menuSettings, settings3, settings4);

    Menu menuFile16 = new Menu("New Projects Setup");
        MenuItem setup1=  new MenuItem("Settings for New Projects...");
        MenuItem setup2= new MenuItem("Run Configuration Templates...");
        MenuItem setup3= new MenuItem("Structure...");
        SeparatorMenuItem setupseparator1 = new SeparatorMenuItem();
        MenuItem setup4= new MenuItem("Save Project as Template...");
        MenuItem setup5= new MenuItem("Manage Project Templates...");
        menuFile16.getItems().addAll(setup1, setup2, setup3, setupseparator1, setup4, setup5);

    MenuItem menuFile17 = new MenuItem("Save File as Template...");
    SeparatorMenuItem separatorMenuItem5 = new SeparatorMenuItem();
    Menu menuFile18 = new Menu("Export");
        MenuItem menuExport1 = new MenuItem("Files or Selection to HTML...");
        MenuItem menuExport2 = new MenuItem("Project to Eclipse...");
        menuFile18.getItems().addAll(menuExport1, menuExport2);

    MenuItem menuFile19 = new MenuItem("Print...");
        Image imagenImpresora = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\Interfaz_IntelliJ\\Imagenes\\print.png");

        ImageView imageViewImpresora = new ImageView(imagenImpresora);
        imageViewImpresora.setFitHeight(15);
        imageViewImpresora.setFitWidth(15);
        menuFile19.setGraphic(imageViewImpresora);

    SeparatorMenuItem separatorMenuItem6 = new SeparatorMenuItem();
    MenuItem menuFile20 = new MenuItem("Power Save Mode");
    SeparatorMenuItem separatorMenuItem7 = new SeparatorMenuItem();
    MenuItem menuFile21 = new MenuItem("Exit");

        Image imagenExit = new Image("file:C:\\Users\\maria\\Desktop\\Tema_2\\src\\main\\java\\org\\example\\tema_2\\T2\\exit_dark.png");
        ImageView imageViewExit = new ImageView(imagenExit);
        imageViewExit.setFitHeight(15);
        imageViewExit.setFitWidth(15);
        menuFile21.setGraphic(imageViewExit);

    file.getItems().addAll(menuFile1, menuFile2, menuFile3, menuFile4, separatorMenuItem,
                           menuFile5, separatorMenuItem2, menuFile6, menuFile7, menuFile8,
                           separatorMenuItem3, menuFile9,separatorMenuItem4,
                           menuFile10, menuFile11, menuFile12, menuFile13, menuFile14,
                           menuFile15, menuFile16, menuFile17, separatorMenuItem5,
                           menuFile18, menuFile19, separatorMenuItem6,
                           menuFile20, separatorMenuItem7,
                           menuFile21);


    Menu edit = new Menu("Edit");
    Menu view = new Menu("View");
    Menu navigate = new Menu("Navigate");
    Menu code =  new Menu("Code");
    Menu refactor = new Menu("Refactor");
    Menu run =  new Menu("Run");
    Menu build = new Menu("Build");
    Menu tools = new Menu("Tools");
    Menu VCS = new Menu("VCS");
    Menu window = new Menu("Window");
    Menu help = new Menu("Help");


    //Menu menu
    menuBar.getMenus().addAll(file,edit,view,code,refactor,run,build,tools,VCS,window,help);
    menuBar.setStyle("-fx-background-color: #eea3ba;");
        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setStyle("-fx-background-color: #643140");

        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();

    primaryStage.setScene(scene);
    primaryStage.setTitle("Menu IntelliJ 1");
    primaryStage.show();

    }
}
