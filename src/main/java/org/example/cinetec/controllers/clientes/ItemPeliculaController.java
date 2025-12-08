package org.example.cinetec.controllers.clientes;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import org.example.cinetec.models.PeliculaModel;

import java.io.File;

public class ItemPeliculaController {

    @FXML private VBox cardContainer;
    @FXML private ImageView imgPoster;
    @FXML private Label lblTitulo;
    @FXML private Label lblClasificacion;
    @FXML private Label lblDuracion;

    private PeliculaModel pelicula;
    private Runnable onSelectAction; // Una forma elegante de manejar el click

    public void setData(PeliculaModel pelicula, Runnable onSelectAction) {
        this.pelicula = pelicula;
        this.onSelectAction = onSelectAction;

        // 1. Setear Textos
        lblTitulo.setText(pelicula.getTituloPelicula());
        lblClasificacion.setText(pelicula.getClasificacion());
        lblDuracion.setText(pelicula.getDuracion() + " min");

        // 2. Cargar Imagen (Misma lógica segura que teníamos antes)
        try {
            String ruta = pelicula.getPortada();
            if (ruta != null && !ruta.isEmpty()) {
                File archivo = new File(ruta);
                if (archivo.exists()) {
                    imgPoster.setImage(new Image(archivo.toURI().toString()));
                }
            }
        } catch (Exception e) {
            // Imagen por defecto o vacía
        }

        // 3. Configurar Clic
        cardContainer.setOnMouseClicked(event -> {
            if (this.onSelectAction != null) {
                this.onSelectAction.run();
            }
        });
    }
}