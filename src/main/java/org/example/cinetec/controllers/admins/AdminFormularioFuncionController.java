package org.example.cinetec.controllers.admins;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.example.cinetec.dao.FuncionDAO;
import org.example.cinetec.dao.PeliculaDAO;
import org.example.cinetec.dao.SalaDAO;
import org.example.cinetec.models.FuncionModel;
import org.example.cinetec.models.PeliculaModel;
import org.example.cinetec.models.sala.SalaModel;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class AdminFormularioFuncionController {

    @FXML private ComboBox<PeliculaModel> cmbPelicula;
    @FXML private ComboBox<SalaModel> cmbSala;
    @FXML private TextField txtHora;
    @FXML private TextField txtPrecio;
    @FXML private Button btnGuardar;
    @FXML private Button btnCancelar;

    private FuncionDAO funcionDAO;
    private PeliculaDAO peliculaDAO;
    private SalaDAO salaDAO;

    public AdminFormularioFuncionController() {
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
        cargarCombos();

        btnGuardar.setOnAction(e -> guardarFuncion());
        btnCancelar.setOnAction(e -> cerrar());
    }

    private void cargarCombos() {
        try {
            // Cargar Películas ACTIVAS
            for (PeliculaModel p : peliculaDAO.findAll()) {
                if (p.isActiva()) cmbPelicula.getItems().add(p);
            }

            // Cargar Salas
            cmbSala.getItems().addAll(salaDAO.findAll());

            // Configurar cómo se ven los objetos en el ComboBox
            cmbPelicula.setConverter(new StringConverter<>() {
                @Override public String toString(PeliculaModel p) { return p == null ? "" : p.getTituloPelicula(); }
                @Override public PeliculaModel fromString(String s) { return null; }
            });

            cmbSala.setConverter(new StringConverter<>() {
                @Override public String toString(SalaModel s) { return s == null ? "" : s.getNombreSala() + " (" + s.getTipoSala() + ")"; }
                @Override public SalaModel fromString(String s) { return null; }
            });

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void guardarFuncion() {
        if (cmbPelicula.getValue() == null || cmbSala.getValue() == null ||
                txtHora.getText().isEmpty() || txtPrecio.getText().isEmpty()) {
            mostrarAlerta("Faltan datos", "Por favor llena todos los campos.");
            return;
        }

        try {
            // 1. Parsear Hora (HH:MM)
            // Añadimos ":00" si el usuario olvida los segundos, para que Time.valueOf no falle
            String horaTexto = txtHora.getText().trim();
            if (horaTexto.length() == 5) horaTexto += ":00";
            LocalTime hora = LocalTime.parse(horaTexto);

            // 2. Parsear Precio
            BigDecimal precio = new BigDecimal(txtPrecio.getText());

            // 3. Crear Modelo
            FuncionModel f = new FuncionModel();
            f.setIdPelicula(cmbPelicula.getValue().getIdPelicula());
            f.setIdSala(cmbSala.getValue().getIdSala());
            f.setFechaFuncion(LocalDate.now()); // ¡OJO! Aquí estamos guardando para HOY.
            // (Idealmente pasaríamos la fecha desde el controlador padre,
            // pero para speedrun asumimos que programas para hoy).
            f.setHoraFuncion(hora);
            f.setPrecioAdulto(precio);
            f.setPrecioNino(precio.multiply(new BigDecimal("0.8"))); // Niño 20% descuento auto
            f.setPrecioEstudiante(precio.multiply(new BigDecimal("0.9"))); // Estudiante 10% descuento auto
            f.setCreadoPor(1); // Admin hardcodeado

            // 4. Guardar
            if (funcionDAO.insert(f)) {
                cerrar();
            } else {
                mostrarAlerta("Error", "No se pudo guardar la función.");
            }

        } catch (DateTimeParseException dt) {
            mostrarAlerta("Error de Hora", "Usa el formato HH:MM (ej. 18:30)");
        } catch (NumberFormatException nf) {
            mostrarAlerta("Error de Precio", "El precio debe ser un número válido.");
        } catch (SQLException e) {
            mostrarAlerta("Error SQL", "Error de base de datos.");
            e.printStackTrace();
        }
    }

    private void cerrar() {
        ((Stage) btnCancelar.getScene().getWindow()).close();
    }

    private void mostrarAlerta(String titulo, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(titulo);
        a.setContentText(msg);
        a.showAndWait();


    }
}