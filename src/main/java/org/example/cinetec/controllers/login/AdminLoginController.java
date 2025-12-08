package org.example.cinetec.controllers.login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.cinetec.dao.AdminDAO;
import org.example.cinetec.models.AdminModel;
import org.example.cinetec.models.sala.SalaModel;
import org.example.cinetec.utils.EncripHash;

import java.io.IOException;
import java.sql.SQLException;

public class AdminLoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtPassword;
    @FXML private Button btnLogin;

    private AdminDAO adminDAO;

    public AdminLoginController() {
        adminDAO = new AdminDAO();
    }

    @FXML
    public void initialize() {
        try{

            AdminModel admin;
            EncripHash hash = EncripHash.getInstance();
            admin = new AdminModel(0, "OwenAdmin", hash.encriptar("Owen2025"), "Owen Hernandez");
            adminDAO.insert(admin);
            admin = new AdminModel(0, "SaulAdmin", hash.encriptar("Saul2025"), "Saul Flores");
            adminDAO.insert(admin);
            SalaModel salaModel = new SalaModel();
            salaModel.iniciarlizarSalas();
        }catch (SQLException e){

        }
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

        try {
            AdminModel adminLogueado = adminDAO.loginAdmin(usuario, passHash);

            if (adminLogueado != null) {
                System.out.println("✅ BIENVENIDO ADMIN: " + adminLogueado.getNombreAdmin());
                abrirPantalla(event, "/org/example/cinetec/views/Admin_Main.fxml");
            } else {
                mostrarAlerta("Error", "Su usuario o contraseña son incorrectos.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error", "Ocurrió un error al intentar iniciar sesión.");
        }
    }

    private void abrirPantalla(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));

            stage.setTitle("CineTEC - Panel de Administración");
            stage.centerOnScreen();
            stage.setMaximized(true); // <--- ¡Pantalla completa!
            stage.setResizable(true); // <--- Permitir que cambie de tamaño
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