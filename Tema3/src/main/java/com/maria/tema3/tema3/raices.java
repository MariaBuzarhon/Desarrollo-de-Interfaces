package com.maria.tema3.tema3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class raices extends Application {

    private FlowPane flowPane;
    private DatePicker datePicker;
    private ListView<HBox> listView;
    private Scene scene1, scene2;

    private final String[] nombres = {
            "Acosta Carvajal, Jhon", "Barreno Tejero, Iván", "Buzarhon Navarro, María",
            "Campos Bermejo, Mario", "Carrasco Murillo, David", "Cerdán Banda, Jorge",
            "Fernandes Gomes, David", "Gómez Espinosa Muñoz, Iker", "Hernández Guerrero, Samuel",
            "Ibáñez del Cerro, Ismael", "Lin, Pablo", "Luque Ruiz, Carmen Jesús",
            "Muñoz Jiménez, Diego", "Murillo Chavez, Patrick", "Navia Rojo, Pablo",
            "Negro Oliva, Sergio", "Quicaño Huapaya, Sergio", "Rivera Garrido, Raúl",
            "Rodríguez Rodríguez, David", "Ruiz Clemente, Alber", "Samraoui Samraoui, Hiba",
            "Vaquero Portillo, Eric", "Venegas Cárdenas, Andrés", "Zambrano Álvarez, Naim"
    };

    @Override
    public void start(Stage primaryStage) {

        datePicker = new DatePicker();

        Button buttonAceptar = crearBotonConIcono("Aceptar", "/com/maria/tema3/tema3/Sign-check-icon.png");
        Button buttonBorrar  = crearBotonConIcono("Borrar", "/com/maria/tema3/tema3/borrar.png");
        Button buttonCancelar = crearBotonConIcono("Cancelar", "/com/maria/tema3/tema3/Flat_cross_icon.svg.png");

        buttonBorrar.setContentDisplay(ContentDisplay.TOP);
        buttonCancelar.setContentDisplay(ContentDisplay.TOP);
        buttonAceptar.setContentDisplay(ContentDisplay.TOP);
        HBox hBoxBotones = new HBox(10, buttonAceptar, buttonBorrar, buttonCancelar);
        hBoxBotones.setAlignment(Pos.CENTER_RIGHT);
        hBoxBotones.setPadding(new Insets(10));


        AnchorPane anchorPane = new AnchorPane(datePicker, hBoxBotones);
        AnchorPane.setLeftAnchor(datePicker, 10.0);
        AnchorPane.setRightAnchor(hBoxBotones, 10.0);

        flowPane = new FlowPane();
        flowPane.setPadding(new Insets(10));
        flowPane.setHgap(20);
        flowPane.setVgap(20);
        flowPane.setAlignment(Pos.CENTER);

        for (int i = 0; i < nombres.length; i++) {
            VBox vBoxAlumno = crearVBoxAlumno(i + 1, nombres[i]);
            flowPane.getChildren().add(vBoxAlumno);
        }

        ScrollPane scrollPane = new ScrollPane(flowPane);
        scrollPane.setFitToWidth(true);

        VBox vBoxPrincipal = new VBox(anchorPane, scrollPane);
        scene1 = new Scene(vBoxPrincipal, 900, 700);

        listView = new ListView<>();
        StackPane stackPane = new StackPane(new Label("Lista: "));
        SplitPane splitPane = new SplitPane(listView, stackPane);
        scene2 = new Scene(splitPane, 900, 700);

        buttonAceptar.setOnAction(e -> mostrarAsistencias(primaryStage));
        buttonBorrar.setOnAction(e -> borrarSelecciones());
        buttonCancelar.setOnAction(e -> primaryStage.setScene(scene1));

        primaryStage.setTitle("Asistencia");
        primaryStage.setScene(scene1);
        primaryStage.show();
    }

    private Button crearBotonConIcono(String texto, String rutaIcono) {
        Image imagen = new Image(getClass().getResourceAsStream(rutaIcono));
        ImageView icono = new ImageView(imagen);
        icono.setFitWidth(20);
        icono.setFitHeight(20);
        icono.setPreserveRatio(true);
        return new Button(texto, icono);
    }

    private VBox crearVBoxAlumno(int numero, String nombre) {
        Label labelNombre = new Label(nombre);

        ImageView imageView;
        try {
            imageView = new ImageView(new Image("file:" + numero + ".jpg"));
        } catch (Exception e) {
            imageView = new ImageView(new Image("file:user-200.jpg"));
        }
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setPreserveRatio(true);

        RadioButton rbPresente = new RadioButton("Presente");
        RadioButton rbTarde = new RadioButton("Tarde");
        RadioButton rbAusente = new RadioButton("Ausente");

        ToggleGroup grupo = new ToggleGroup();
        rbPresente.setToggleGroup(grupo);
        rbTarde.setToggleGroup(grupo);
        rbAusente.setToggleGroup(grupo);

        HBox hBoxRadio = new HBox(10, rbPresente, rbTarde, rbAusente);
        hBoxRadio.setAlignment(Pos.CENTER);

        VBox vBox = new VBox(10, labelNombre, imageView, hBoxRadio);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(10));
        vBox.setStyle("-fx-border-color: #eaa6cd; -fx-border-radius: 10; -fx-border-width: 1;");
        return vBox;
    }

    private void mostrarAsistencias(Stage stage) {
        listView.getItems().clear();

        for (int i = 0; i < flowPane.getChildren().size(); i++) {
            VBox vBox = (VBox) flowPane.getChildren().get(i);
            Label labelNombre = (Label) vBox.getChildren().get(0);
            HBox hBox = (HBox) vBox.getChildren().get(2);
            RadioButton radioButton = (RadioButton) hBox.getChildren().get(0);
            ToggleGroup grupo = radioButton.getToggleGroup();

            if (grupo.getSelectedToggle() != null) {
                RadioButton seleccionado = (RadioButton) grupo.getSelectedToggle();
                Label labelFecha = new Label(datePicker.getValue() != null ? datePicker.getValue().toString() : "Sin fecha");
                Label labelAsistencia = new Label(seleccionado.getText());

                HBox fila = new HBox(20, labelNombre, labelFecha, labelAsistencia);
                fila.setPadding(new Insets(5));
                listView.getItems().add(fila);
            }
        }

        stage.setScene(scene2);
    }

    private void borrarSelecciones() {
        for (int i = 0; i < flowPane.getChildren().size(); i++) {
            VBox vBox = (VBox) flowPane.getChildren().get(i);
            HBox hBox = (HBox) vBox.getChildren().get(2);
            RadioButton radioButton = (RadioButton) hBox.getChildren().get(0);
            ToggleGroup grupo = radioButton.getToggleGroup();
            grupo.selectToggle(null);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
