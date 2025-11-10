package com.maria.tema3.demo.LOGIN;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class T4_2_Login_Controller {

    @FXML
    private Button botonSignin;

    @FXML
    private CheckBox checkboxLogin;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField passwordTextField;

    @FXML
    private TextField usernameTextField;

    @FXML
    public void initialize() {
        // Estado inicial
        botonSignin.setDisable(true);
        checkboxLogin.setDisable(true);

        // Mostrar/ocultar campo visible de contraseña
        passwordTextField.managedProperty().bind(checkboxLogin.selectedProperty());
        passwordTextField.visibleProperty().bind(checkboxLogin.selectedProperty());

        passwordField.managedProperty().bind(checkboxLogin.selectedProperty().not());
        passwordField.visibleProperty().bind(checkboxLogin.selectedProperty().not());

        // Sincronizar el texto de ambos campos
        passwordTextField.textProperty().bindBidirectional(passwordField.textProperty());

        // Activar/desactivar botón y checkbox según contenido
        usernameTextField.textProperty().addListener((obs, oldVal, newVal) -> validateFields());
        passwordField.textProperty().addListener((obs, oldVal, newVal) -> validateFields());
    }

    private void validateFields() {
        boolean filled = !usernameTextField.getText().isEmpty() && !passwordField.getText().isEmpty();
        botonSignin.setDisable(!filled);
        checkboxLogin.setDisable(!filled);
    }
}
