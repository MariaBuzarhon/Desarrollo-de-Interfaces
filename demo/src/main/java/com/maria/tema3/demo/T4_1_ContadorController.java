package com.maria.tema3.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class T4_1_ContadorController {

    @FXML
    private Button botonContador;

    @FXML
    private Button botonReiniciar;

    @FXML
    private Label labelNumero;

    @FXML
    void incrementarContador(ActionEvent event) {
        int numero = Integer.parseInt(labelNumero.getText());
        numero++;
        labelNumero.setText(Integer.toString(numero));
    }

    @FXML
    void reiniciarContador(ActionEvent event) {
    int numero =  Integer.parseInt(labelNumero.getText());
    numero = 0;
    labelNumero.setText(Integer.toString(numero));

    }

}
