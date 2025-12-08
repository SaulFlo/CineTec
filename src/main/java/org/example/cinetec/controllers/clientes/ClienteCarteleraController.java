package org.example.cinetec.controllers.clientes;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.cinetec.dao.PeliculaDAO;
import org.example.cinetec.models.PeliculaModel;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ClienteCarteleraController {

    @FXML private TextField txtBuscar;
    @FXML private TilePane tileCartelera;

    private PeliculaDAO peliculaDAO;
    private List<PeliculaModel> todasLasPeliculas; // Lista completa para filtrar

    public ClienteCarteleraController() {
        try {
            this.peliculaDAO = new PeliculaDAO();
            this.todasLasPeliculas = new ArrayList<>();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        // 1. Cargar películas de la BD
        cargarPeliculasBD();

        // 2. Mostrar todas al inicio
        mostrarPeliculas(todasLasPeliculas);

        // 3. Configurar el Buscador (Filtrado en tiempo real)
        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> filtrarCartelera(newValue));
    }

    private void cargarPeliculasBD() {
        try {
            List<PeliculaModel> lista = peliculaDAO.findAll();

            // Solo guardamos en memoria las que estén ACTIVAS
            todasLasPeliculas = lista.stream()
                    .filter(PeliculaModel::isActiva)
                    .collect(Collectors.toList());

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Error al cargar cartelera de la BD");
        }
    }

    private void filtrarCartelera(String busqueda) {
        if (busqueda == null || busqueda.isEmpty()) {
            mostrarPeliculas(todasLasPeliculas);
            return;
        }

        String texto = busqueda.toLowerCase();

        List<PeliculaModel> filtradas = todasLasPeliculas.stream()
                .filter(p -> p.getTituloPelicula().toLowerCase().contains(texto))
                .collect(Collectors.toList());

        mostrarPeliculas(filtradas);
    }

    private void mostrarPeliculas(List<PeliculaModel> lista) {
        tileCartelera.getChildren().clear();

        try {
            for (PeliculaModel peli : lista) {
                // 1. Cargar el FXML de la tarjeta individual
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/cinetec/views/Item_Pelicula.fxml"));
                VBox tarjeta = loader.load();

                // 2. Obtener el controlador de ESA tarjeta específica
                org.example.cinetec.controllers.clientes.ItemPeliculaController controller = loader.getController();

                // 3. Pasarle los datos y la acción a ejecutar al hacer clic
                controller.setData(peli, () -> irADetallePelicula(peli));

                // 4. Agregar la tarjeta visual al grid
                tileCartelera.getChildren().add(tarjeta);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al cargar la plantilla de la película.");
        }
    }

    private void irADetallePelicula(PeliculaModel peli) {
        try {
            // 1. Cargar la vista de detalle
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/cinetec/views/Cliente_DetallePelicula.fxml"));
            Parent root = loader.load();

            // 2. Obtener el controlador y pasarle la película
            ClienteDetallePeliculaController controller = loader.getController();
            controller.setDatosPelicula(peli);

            // 3. Cambiar la escena
            Stage stage = (Stage) tileCartelera.getScene().getWindow();
            stage.getScene().setRoot(root); // Cambiamos el contenido de la ventana

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al abrir detalle de película");
        }
    }
}