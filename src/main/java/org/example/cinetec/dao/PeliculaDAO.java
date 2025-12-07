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
        String sql = "SELECT * FROM pelicula WHERE id_pelicula = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);

        ResultSet rs = stmt.executeQuery();

        if (!rs.next()) return null;

        return mapRow(rs);
    }

    public List<PeliculaModel> findAll() throws SQLException {
        String sql = "SELECT * FROM pelicula";
        PreparedStatement stmt = connection.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        List<PeliculaModel> lista = new ArrayList<>();

        while (rs.next()) {
            lista.add(mapRow(rs));
        }

        return lista;
    }

    public boolean insert(PeliculaModel p) throws SQLException {
        String sql = """
        INSERT INTO pelicula (titulo, descripcion, director, productora,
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
        String sql = """
            UPDATE pelicula SET
            titulo = ?, descripcion = ?, director = ?, productora = ?,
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
        String sql = "DELETE FROM pelicula WHERE id_pelicula = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);
        return stmt.executeUpdate() > 0;
    }

    private PeliculaModel mapRow(ResultSet rs) throws SQLException {
        return new PeliculaModel.Builder()
                .withIdPelicula(rs.getInt("id_pelicula"))
                .withTitulo(rs.getString("titulo"))
                .withDescripcion(rs.getString("descripcion"))
                .withDirector(rs.getString("director"))
                .withProductora(rs.getString("productora"))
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
