package org.example.cinetec.controllers.admins;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.io.IOException;

public class AdminMainController {

    // Botones del menú lateral
    @FXML private Button btnPeliculas;
    @FXML private Button btnFunciones;
    @FXML private Button btnSalas;
    @FXML private Button btnPrecios;
    @FXML private Button btnSalir;

    @FXML
    public void initialize() {
        // Asignar acción al botón de Películas
        btnPeliculas.setOnAction(event -> abrirGestionPeliculas(event));

        // El botón de Salir (Cerrar Sesión)
        btnSalir.setOnAction(event -> cerrarSesion(event));
        btnFunciones.setOnAction(e -> cambiarPantalla(e, "/org/example/cinetec/views/Gestion_Funciones.fxml", "Gestión de Funciones"));
    }

    private void abrirGestionPeliculas(ActionEvent event) {
        cambiarPantalla(event, "/org/example/cinetec/views/Gestion_Peliculas.fxml", "Gestión de Películas");
    }

    private void cerrarSesion(ActionEvent event) {
        // Te regresa al Login de Admin
        cambiarPantalla(event, "/org/example/cinetec/views/AdminLogin.fxml", "Login Admin");
    }

    // Método genérico para cambiar de ventana conservando el tamaño maximizado
    private void cambiarPantalla(ActionEvent event, String fxmlPath, String titulo) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("CineTEC - " + titulo);

            // Truco para que no se achique la ventana al cambiar
            if (!fxmlPath.contains("Login")) { // Si NO es login, mantenla maximizada
                stage.setMaximized(true);
            } else {
                // Si es login, hazla chiquita de nuevo
                stage.setWidth(450);
                stage.setHeight(550);
                stage.centerOnScreen();
                stage.setMaximized(false);
            }

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error cargando vista: " + fxmlPath);
        }
    }
}