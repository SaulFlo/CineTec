package org.example.cinetec.controllers.login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.cinetec.dao.UsuarioDAO;
import org.example.cinetec.models.UsuarioModel;
import org.example.cinetec.utils.EncripHash;

import java.io.IOException;

public class UserLoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtPassword;
    @FXML private Button btnLogin;
    @FXML private Label lblGoToRegister;

    private UsuarioDAO usuarioDAO;

    public UserLoginController() {
        usuarioDAO = new UsuarioDAO();
    }

    @FXML
    public void initialize() {
        lblGoToRegister.setOnMouseClicked(event -> {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/example/cinetec/views/Registro_Usuario.fxml"));
                Stage stage = (Stage) lblGoToRegister.getScene().getWindow();

                Scene  scene = new Scene(root);
                stage.setScene(scene);

                stage.sizeToScene();
                stage.centerOnScreen();

                stage.setTitle("CineTec - Registro");


            } catch (IOException e) { e.printStackTrace(); }
        });
    }

    @FXML
    private void handleLoginButtonClick(ActionEvent event) {
        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();

        if (usuario.isEmpty() || password.isEmpty()) {
            mostrarAlerta("Error", "Por favor ingresa tus credenciales.");
            return;
        }

        String passHash = EncripHash.getInstance().encriptar(password);

        UsuarioModel userLogueado = usuarioDAO.loginUsuario(usuario, passHash);

        if (userLogueado != null) {
            System.out.println("✅ BIENVENIDO USUARIO: " + userLogueado.getNombreUsuario());

            abrirPantalla(event, "/org/example/cinetec/views/Cliente_Cartelera.fxml");
        } else {
            mostrarAlerta("Error", "Su usuario o contraseña son incorrectos.");
        }
    }

    private void abrirPantalla(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setResizable(true);
            stage.centerOnScreen();
            stage.setTitle("CineTEC - Cartelera");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta("Error", "no se pudo cargar la vista" + fxmlPath);
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}