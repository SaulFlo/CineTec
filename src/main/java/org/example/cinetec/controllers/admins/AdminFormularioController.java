package org.example.cinetec.controllers.admins;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.cinetec.dao.PeliculaDAO;
import org.example.cinetec.models.PeliculaModel;

import java.io.File;
import java.sql.SQLException;
import java.time.LocalDate;

public class AdminFormularioController {

    // Campos del FXML
    @FXML private TextField txtTitulo;
    @FXML private ComboBox<String> cmbClasificacion;
    @FXML private TextField txtDuracion;
    @FXML private TextField txtDirector;
    @FXML private TextArea txtDescripcion;
    @FXML private StackPane btnSubirImagen;
    @FXML private ImageView imgPreview;
    @FXML private Label lblInstruccion;
    @FXML private Button btnGuardar;
    @FXML private Button btnCancelar;

    // Variable para guardar la ruta de la imagen seleccionada
    private String rutaImagenSeleccionada = "";

    private PeliculaDAO peliculaDAO;

    public AdminFormularioController() {
        try {
            this.peliculaDAO = new PeliculaDAO();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        // 1. Configurar el botón de subir imagen (El StackPane funciona como botón)
        btnSubirImagen.setOnMouseClicked(event -> abrirExploradorArchivos());

        // 2. Configurar botones de acción
        btnGuardar.setOnAction(event -> guardarPelicula());
        btnCancelar.setOnAction(event -> cerrarVentana());
    }

    private void abrirExploradorArchivos() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar Póster de la Película");

        // Filtro para ver solo imágenes
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );

        // Obtener la ventana actual para mostrar el diálogo encima
        Stage stage = (Stage) btnSubirImagen.getScene().getWindow();
        File archivoSeleccionado = fileChooser.showOpenDialog(stage);

        if (archivoSeleccionado != null) {
            // Guardamos la ruta absoluta (C:/Users/...)
            // NOTA: En un proyecto real, copiaríamos la imagen a una carpeta del proyecto.
            // Para el speedrun, guardar la ruta absoluta funciona en tu compu local.
            this.rutaImagenSeleccionada = archivoSeleccionado.getAbsolutePath();

            // Mostrar previsualización
            Image image = new Image(archivoSeleccionado.toURI().toString());
            imgPreview.setImage(image);

            // Ocultar el texto de "Clic para subir"
            lblInstruccion.setVisible(false);
        }
    }

    private void guardarPelicula() {
        // 1. Validaciones simples
        if (txtTitulo.getText().isEmpty() || txtDirector.getText().isEmpty() ||
                txtDuracion.getText().isEmpty() || cmbClasificacion.getValue() == null) {
            mostrarAlerta("Campos vacíos", "Por favor llena todos los campos obligatorios.");
            return;
        }

        try {
            // 2. Convertir duración a entero
            int duracion = Integer.parseInt(txtDuracion.getText());

            // 3. Crear el Modelo usando el BUILDER (Patrón de diseño de tu compañero)
            PeliculaModel nuevaPeli = new PeliculaModel.Builder()
                    .withTitulo(txtTitulo.getText())
                    .withDescripcion(txtDescripcion.getText())
                    .withDirector(txtDirector.getText())
                    .withClasificacion(cmbClasificacion.getValue())
                    .withDuracion(duracion)
                    .withPortada(rutaImagenSeleccionada) // Guardamos la ruta
                    .withProductora("N/A") // Campo requerido en BD pero no en form por ahora
                    .withFechaLanzamiento(LocalDate.now()) // Default hoy
                    .withFechaSalida(LocalDate.now().plusMonths(1)) // Default 1 mes
                    .withActiva(true)
                    .withCreadoPor(1) // IMPORTANTE: Ponemos el ID del Admin (Hardcodeado por speedrun)
                    .build();

            // 4. Insertar en BD
            if (peliculaDAO.insert(nuevaPeli)) {
                mostrarInformacion("Éxito", "Película guardada correctamente.");
                cerrarVentana();
            } else {
                mostrarAlerta("Error", "No se pudo guardar en la base de datos.");
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error de formato", "La duración debe ser un número entero (minutos).");
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error SQL", "Error al conectar con la base de datos.");
        }
    }

    private void cerrarVentana() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(String titulo, String msj) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(msj);
        alert.showAndWait();
    }

    private void mostrarInformacion(String titulo, String msj) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(msj);
        alert.showAndWait();
    }
}