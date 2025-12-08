package org.example.cinetec.controllers.admins;

import javafx.beans.property.SimpleStringProperty;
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
import org.example.cinetec.dao.FuncionDAO;
import org.example.cinetec.dao.PeliculaDAO;
import org.example.cinetec.dao.SalaDAO;
import org.example.cinetec.models.FuncionModel;
import org.example.cinetec.models.PeliculaModel;
import org.example.cinetec.models.sala.SalaModel;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminFuncionesController {

    @FXML private Button btnVolver;
    @FXML private DatePicker dpFecha;
    @FXML private Button btnCrearFuncion;
    @FXML private TableView<FuncionModel> tblFunciones;

    // Columnas
    @FXML private TableColumn<FuncionModel, Integer> colId;
    @FXML private TableColumn<FuncionModel, String> colPelicula; // String, no Integer
    @FXML private TableColumn<FuncionModel, String> colSala;     // String, no Integer
    @FXML private TableColumn<FuncionModel, String> colHorario;
    @FXML private TableColumn<FuncionModel, Double> colPrecio;
    @FXML private TableColumn<FuncionModel, String> colAcciones; // (Opcional)

    private FuncionDAO funcionDAO;
    private PeliculaDAO peliculaDAO;
    private SalaDAO salaDAO;

    // Mapas para "Traducir" IDs a Nombres rápidamente
    private Map<Integer, String> mapaPeliculas = new HashMap<>();
    private Map<Integer, String> mapaSalas = new HashMap<>();

    public AdminFuncionesController() {
        try {
            funcionDAO = new FuncionDAO();
            peliculaDAO = new PeliculaDAO();
            salaDAO = new SalaDAO();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        // 1. Cargar diccionarios (Para saber qué ID es qué Nombre)
        cargarMapasAuxiliares();

        // 2. Configurar DatePicker (Por defecto HOY)
        dpFecha.setValue(LocalDate.now());
        dpFecha.valueProperty().addListener((obs, oldVal, newVal) -> cargarFuncionesDelDia());

        // 3. Configurar Columnas
        colId.setCellValueFactory(new PropertyValueFactory<>("idFuncion"));

        // TRUCO: Usamos el mapa para mostrar el NOMBRE, no el ID
        colPelicula.setCellValueFactory(cellData -> {
            int idPeli = cellData.getValue().getIdPelicula();
            return new SimpleStringProperty(mapaPeliculas.getOrDefault(idPeli, "ID: " + idPeli));
        });

        colSala.setCellValueFactory(cellData -> {
            int idSala = cellData.getValue().getIdSala();
            return new SimpleStringProperty(mapaSalas.getOrDefault(idSala, "ID: " + idSala));
        });

        colHorario.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getHoraFuncion().toString()));

        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioAdulto")); // Mostramos precio adulto base

        // 4. Botones
        btnVolver.setOnAction(e -> irAlMenuPrincipal(e));
        btnCrearFuncion.setOnAction(e -> abrirFormularioFuncion());

        // 5. Cargar datos iniciales
        cargarFuncionesDelDia();
    }

    private void cargarMapasAuxiliares() {
        try {
            // Llenar mapa de Películas
            for (PeliculaModel p : peliculaDAO.findAll()) {
                mapaPeliculas.put(p.getIdPelicula(), p.getTituloPelicula());
            }
            // Llenar mapa de Salas
            for (SalaModel s : salaDAO.findAll()) {
                mapaSalas.put(s.getIdSala(), s.getNombreSala() + " (" + s.getTipoSala() + ")");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void cargarFuncionesDelDia() {
        LocalDate fechaSeleccionada = dpFecha.getValue();
        if (fechaSeleccionada == null) return;

        try {
            // SPEEDRUN: Traemos todas y filtramos en Java (menos eficiente pero no hay que tocar DAO)
            List<FuncionModel> todas = funcionDAO.findAll();

            ObservableList<FuncionModel> funcionesDelDia = FXCollections.observableArrayList();

            for (FuncionModel f : todas) {
                if (f.getFechaFuncion().equals(fechaSeleccionada)) {
                    funcionesDelDia.add(f);
                }
            }

            tblFunciones.setItems(funcionesDelDia);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void abrirFormularioFuncion() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/cinetec/views/Formulario_Funcion.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Nueva Función");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            // Recargar al volver
            cargarFuncionesDelDia();

        } catch (IOException e) {
            e.printStackTrace();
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
}