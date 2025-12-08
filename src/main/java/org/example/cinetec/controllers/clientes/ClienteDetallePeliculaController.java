package org.example.cinetec.controllers.clientes;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;
import org.example.cinetec.dao.FuncionDAO;
import org.example.cinetec.dao.SalaDAO;
import org.example.cinetec.models.FuncionModel;
import org.example.cinetec.models.PeliculaModel;
import org.example.cinetec.models.sala.SalaModel;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ClienteDetallePeliculaController {

    @FXML private Button btnRegresar;
    @FXML private ImageView imgPoster;
    @FXML private Label lblTitulo;
    @FXML private Label lblClasificacion;
    @FXML private Label lblDuracion;
    @FXML private Label lblDirector;
    @FXML private TextArea txtSinopsis;
    @FXML private FlowPane containerHorarios;
    @FXML private Label lblEstado;

    private PeliculaModel peliculaActual;
    private FuncionDAO funcionDAO;
    private SalaDAO salaDAO;

    public ClienteDetallePeliculaController() {
        try {
            funcionDAO = new FuncionDAO();
            salaDAO = new SalaDAO();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        btnRegresar.setOnAction(e -> volverACartelera());
    }

    // Este método lo llamamos desde la Cartelera para pasarle la info
    public void setDatosPelicula(PeliculaModel pelicula) {
        this.peliculaActual = pelicula;
        cargarInfoVisual();
        cargarHorarios();
    }

    private void cargarInfoVisual() {
        lblTitulo.setText(peliculaActual.getTituloPelicula());
        lblClasificacion.setText(peliculaActual.getClasificacion());
        lblDuracion.setText(peliculaActual.getDuracion() + " min");
        lblDirector.setText("Director: " + peliculaActual.getDirectorPelicula());
        txtSinopsis.setText(peliculaActual.getDescripcionPelicula());

        // Cargar imagen
        try {
            if (peliculaActual.getPortada() != null) {
                File file = new File(peliculaActual.getPortada());
                if (file.exists()) {
                    imgPoster.setImage(new Image(file.toURI().toString()));
                }
            }
        } catch (Exception e) { /* Ignorar */ }
    }

    private void cargarHorarios() {
        containerHorarios.getChildren().clear();
        LocalDate hoy = LocalDate.now();

        try {
            // Buscamos funciones de esta película para la fecha de HOY
            // (Asumimos que funcionDAO.findByFechaAndPelicula existe y funciona)
            List<FuncionModel> funciones = funcionDAO.findByFechaAndPelicula(hoy, peliculaActual.getIdPelicula());

            if (funciones.isEmpty()) {
                lblEstado.setText("No hay funciones hoy");
                lblEstado.setStyle("-fx-text-fill: #E50914; -fx-font-weight: bold;");
                return;
            }

            // Crear un botón por cada función
            for (FuncionModel funcion : funciones) {
                // Necesitamos saber qué tipo de sala es (TRADICIONAL, IMAX...)
                SalaModel sala = salaDAO.findById(funcion.getIdSala());

                String textoBoton = funcion.getHoraFuncion().toString().substring(0, 5) + "\n" + sala.getTipoSala();

                Button btnFuncion = new Button(textoBoton);
                btnFuncion.getStyleClass().add("accent"); // Estilo bonito
                btnFuncion.setStyle("-fx-font-size: 14px; -fx-min-width: 120px; -fx-text-alignment: center;");

                // ACCIÓN AL DAR CLIC EN EL HORARIO
                btnFuncion.setOnAction(e -> irASeleccionButacas(funcion));

                containerHorarios.getChildren().add(btnFuncion);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void irASeleccionButacas(FuncionModel funcion) {
        // AQUÍ CONECTAREMOS LO DE TU COMPAÑERO MÁS ADELANTE
        System.out.println("✅ Cliente eligió función ID: " + funcion.getIdFuncion() + " a las " + funcion.getHoraFuncion());

        // TODO: Abrir Cliente_SeleccionAsientos.fxml y pasarle 'funcion' y 'peliculaActual'
    }

    private void volverACartelera() {
        try {
            // Regresamos a la vista anterior (Cartelera)
            // Nota: Podríamos optimizar no recargando todo, pero para speedrun está bien.
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/cinetec/views/Cliente_Cartelera.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) btnRegresar.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}