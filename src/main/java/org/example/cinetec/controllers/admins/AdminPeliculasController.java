package org.example.cinetec.controllers.admins;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.cinetec.dao.PeliculaDAO;
import org.example.cinetec.models.PeliculaModel;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class AdminPeliculasController {

    // --- Elementos FXML ---
    @FXML private Button btnVolver;
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbTipoSala;
    @FXML private Button btnNuevaPelicula;
    @FXML private Label lblEstadoFiltro;

    // Tabla y Columnas
    @FXML private TableView<PeliculaModel> tblPeliculas;
    @FXML private TableColumn<PeliculaModel, Integer> colId;
    @FXML private TableColumn<PeliculaModel, String> colTitulo;
    @FXML private TableColumn<PeliculaModel, String> colGenero;
    @FXML private TableColumn<PeliculaModel, Integer> colDuracion;
    @FXML private TableColumn<PeliculaModel, String> colClasificacion;
    @FXML private TableColumn<PeliculaModel, Boolean> colEstado;

    // --- Lógica y Datos ---
    private PeliculaDAO peliculaDAO;
    private ObservableList<PeliculaModel> listaPeliculas;

    public AdminPeliculasController() {
        try {
            this.peliculaDAO = new PeliculaDAO();
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Error crítico conectando a BD Películas");
        }
    }

    @FXML
    public void initialize() {
        // 1. Configurar las columnas de la tabla
        colId.setCellValueFactory(new PropertyValueFactory<>("idPelicula"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("tituloPelicula"));
        colGenero.setCellValueFactory(new PropertyValueFactory<>("directorPelicula"));
        colDuracion.setCellValueFactory(new PropertyValueFactory<>("duracion"));
        colClasificacion.setCellValueFactory(new PropertyValueFactory<>("clasificacion"));

        // Columna Estado (Verde/Rojo)
        colEstado.setCellValueFactory(new PropertyValueFactory<>("activa"));
        colEstado.setCellFactory(col -> new TableCell<PeliculaModel, Boolean>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item ? "Activa" : "Inactiva");
                    setStyle(item ? "-fx-text-fill: #2e7d32; -fx-font-weight: bold;"
                            : "-fx-text-fill: #E50914; -fx-font-weight: bold;");
                }
            }
        });

        // 2. Cargar datos
        cargarDatosTabla();

        // 3. Configurar acciones de botones
        btnVolver.setOnAction(event -> irAlMenuPrincipal(event));

        // --- CAMBIO AQUÍ: Directo al formulario manual, sin preguntas ---
        btnNuevaPelicula.setOnAction(event -> abrirFormularioManual());

        // 4. Filtro de búsqueda
        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> filtrarPeliculas(newValue));
    }

    private void cargarDatosTabla() {
        try {
            List<PeliculaModel> lista = peliculaDAO.findAll();
            // Verificamos que la lista no sea null para evitar errores si la BD está vacía
            if (lista != null) {
                listaPeliculas = FXCollections.observableArrayList(lista);
                tblPeliculas.setItems(listaPeliculas);
            }
        } catch (SQLException e) {
            mostrarAlerta("Error BD", "No se pudieron cargar las películas");
            e.printStackTrace();
        }
    }

    private void filtrarPeliculas(String busqueda) {
        if (listaPeliculas == null) return; // Protección contra nulos

        if (busqueda == null || busqueda.isEmpty()) {
            tblPeliculas.setItems(listaPeliculas);
            return;
        }

        String lowerCaseFilter = busqueda.toLowerCase();
        ObservableList<PeliculaModel> filtrada = listaPeliculas.filtered(p ->
                p.getTituloPelicula().toLowerCase().contains(lowerCaseFilter)
        );

        tblPeliculas.setItems(filtrada);
    }

    // --- LÓGICA DE VENTANAS ---

    private void abrirFormularioManual() {
        try {
            // NOTA: Asegúrate de que el nombre del archivo sea "Formulario_Pelicula.fxml" (singular)
            // Si tu archivo se llama "Formulario_Peliculas.fxml" (plural), agrégale una 's' abajo.
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/" +
                    "org/example/cinetec/views/Formulario_Peliculas.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Nueva Película - Manual");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            // Al cerrar, recargar la tabla por si se guardó algo
            cargarDatosTabla();

        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta("Error", "No se encontró el archivo FXML: Formulario_Pelicula.fxml");
        }
    }

    private void irAlMenuPrincipal(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/org/example/cinetec/views/Admin_Main.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String titulo, String msj) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msj);
        alert.showAndWait();
    }
}