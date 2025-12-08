package org.example.cinetec.dao;

import org.example.cinetec.models.PeliculaModel;
import org.example.cinetec.models.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeliculaDAO {

    private final Connection connection;

    public PeliculaDAO() throws SQLException {
        this.connection = DatabaseConnection.getConnection();
    }

    public PeliculaModel findById(int id) throws SQLException {
        // CORREGIDO: peliculas (plural) y id_pelicula
        String sql = "SELECT * FROM peliculas WHERE id_pelicula = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);

        ResultSet rs = stmt.executeQuery();

        if (!rs.next()) return null;

        return mapRow(rs);
    }

    public List<PeliculaModel> findAll() throws SQLException {
        // CORREGIDO: peliculas (plural)
        String sql = "SELECT * FROM peliculas";
        PreparedStatement stmt = connection.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        List<PeliculaModel> lista = new ArrayList<>();

        while (rs.next()) {
            lista.add(mapRow(rs));
        }

        return lista;
    }

    public boolean insert(PeliculaModel p) throws SQLException {
        // CORREGIDO: Nombre de tabla 'peliculas' y nombres de columnas (titulo_pelicula, etc.)
        String sql = """
        INSERT INTO peliculas (titulo_pelicula, descripcion_pelicula, director_pelicula, productora_pelicula,
                              fecha_lanzamiento, fecha_salida, clasificacion,
                              duracion, portada, activa, creado_por)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, p.getTituloPelicula());
            stmt.setString(2, p.getDescripcionPelicula());
            stmt.setString(3, p.getDirectorPelicula());
            stmt.setString(4, p.getProductoraPelicula());
            stmt.setDate(5, p.getFechaLanzamiento() != null ? Date.valueOf(p.getFechaLanzamiento()) : null);
            stmt.setDate(6, p.getFechaSalida() != null ? Date.valueOf(p.getFechaSalida()) : null);
            stmt.setString(7, p.getClasificacion());
            stmt.setObject(8, p.getDuracion(), Types.INTEGER);
            stmt.setString(9, p.getPortada());
            stmt.setBoolean(10, p.isActiva());
            stmt.setInt(11, p.getCreadoPor());

            return stmt.executeUpdate() > 0;
        }
    }


    public boolean update(PeliculaModel p) throws SQLException {
        // CORREGIDO: Nombre de tabla y columnas
        String sql = """
            UPDATE peliculas SET
            titulo_pelicula = ?, descripcion_pelicula = ?, director_pelicula = ?, productora_pelicula = ?,
            fecha_lanzamiento = ?, fecha_salida = ?, clasificacion = ?,
            duracion = ?, portada = ?, activa = ?, creado_por = ?
            WHERE id_pelicula = ?
        """;

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setString(1, p.getTituloPelicula());
        stmt.setString(2, p.getDescripcionPelicula());
        stmt.setString(3, p.getDirectorPelicula());
        stmt.setString(4, p.getProductoraPelicula());
        stmt.setDate(5, p.getFechaLanzamiento() != null ? Date.valueOf(p.getFechaLanzamiento()) : null);
        stmt.setDate(6, p.getFechaSalida() != null ? Date.valueOf(p.getFechaSalida()) : null);
        stmt.setString(7, p.getClasificacion());
        stmt.setObject(8, p.getDuracion(), Types.INTEGER);
        stmt.setString(9, p.getPortada());
        stmt.setBoolean(10, p.isActiva());
        stmt.setInt(11, p.getCreadoPor());
        stmt.setInt(12, p.getIdPelicula());

        return stmt.executeUpdate() > 0;
    }

    public boolean delete(int id) throws SQLException {
        // CORREGIDO: peliculas
        String sql = "DELETE FROM peliculas WHERE id_pelicula = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);
        return stmt.executeUpdate() > 0;
    }

    private PeliculaModel mapRow(ResultSet rs) throws SQLException {
        // CORREGIDO: Aquí leemos las columnas con el nombre EXACTO de la BD
        return new PeliculaModel.Builder()
                .withIdPelicula(rs.getInt("id_pelicula"))
                .withTitulo(rs.getString("titulo_pelicula"))           // Antes decía "titulo"
                .withDescripcion(rs.getString("descripcion_pelicula")) // Antes decía "descripcion"
                .withDirector(rs.getString("director_pelicula"))       // Antes decía "director"
                .withProductora(rs.getString("productora_pelicula"))   // Antes decía "productora"
                .withFechaLanzamiento(rs.getDate("fecha_lanzamiento") != null ?
                        rs.getDate("fecha_lanzamiento").toLocalDate() : null)
                .withFechaSalida(rs.getDate("fecha_salida") != null ?
                        rs.getDate("fecha_salida").toLocalDate() : null)
                .withClasificacion(rs.getString("clasificacion"))
                .withDuracion((Integer) rs.getObject("duracion"))
                .withPortada(rs.getString("portada"))
                .withActiva(rs.getBoolean("activa"))
                .withCreadoPor(rs.getInt("creado_por"))
                .build();
    }
}