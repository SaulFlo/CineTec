package org.example.cinetec.dao;

import org.example.cinetec.models.FuncionModel;
import org.example.cinetec.models.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionDAO {

    public FuncionModel findById(int id) throws SQLException {
        String sql = "SELECT * FROM funciones WHERE id_funcion = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<FuncionModel> findAll() throws SQLException {
        String sql = "SELECT * FROM funciones";
        List<FuncionModel> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public List<FuncionModel> findByFechaAndPelicula(java.time.LocalDate fecha, int idPelicula) throws SQLException {
        String sql = "SELECT * FROM funciones WHERE fecha_funcion = ? AND id_pelicula = ?";
        List<FuncionModel> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fecha));
            ps.setInt(2, idPelicula);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    public boolean insert(FuncionModel f) throws SQLException {
        String sql = "INSERT INTO funciones (id_sala, id_pelicula, fecha_funcion, hora_funcion, precio_adulto, precio_nino, precio_estudiante, creado_por) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, f.getIdSala());
            ps.setInt(2, f.getIdPelicula());
            ps.setDate(3, Date.valueOf(f.getFechaFuncion()));
            ps.setTime(4, Time.valueOf(f.getHoraFuncion()));
            ps.setBigDecimal(5, f.getPrecioAdulto());
            ps.setBigDecimal(6, f.getPrecioNino());
            ps.setBigDecimal(7, f.getPrecioEstudiante());
            ps.setInt(8, f.getCreadoPor());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(FuncionModel f) throws SQLException {
        String sql = "UPDATE funciones SET id_sala=?, id_pelicula=?, fecha_funcion=?, hora_funcion=?, precio_adulto=?, precio_nino=?, precio_estudiante=?, creado_por=? WHERE id_funcion=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, f.getIdSala());
            ps.setInt(2, f.getIdPelicula());
            ps.setDate(3, Date.valueOf(f.getFechaFuncion()));
            ps.setTime(4, Time.valueOf(f.getHoraFuncion()));
            ps.setBigDecimal(5, f.getPrecioAdulto());
            ps.setBigDecimal(6, f.getPrecioNino());
            ps.setBigDecimal(7, f.getPrecioEstudiante());
            ps.setInt(8, f.getCreadoPor());
            ps.setInt(9, f.getIdFuncion());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM funciones WHERE id_funcion = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private FuncionModel mapRow(ResultSet rs) throws SQLException {
        FuncionModel f = new FuncionModel();
        f.setIdFuncion(rs.getInt("id_funcion"));
        f.setIdSala(rs.getInt("id_sala"));
        f.setIdPelicula(rs.getInt("id_pelicula"));
        Date date = rs.getDate("fecha_funcion");
        if (date != null) f.setFechaFuncion(date.toLocalDate());
        Time time = rs.getTime("hora_funcion");
        if (time != null) f.setHoraFuncion(time.toLocalTime());
        f.setPrecioAdulto(rs.getBigDecimal("precio_adulto"));
        f.setPrecioNino(rs.getBigDecimal("precio_nino"));
        f.setPrecioEstudiante(rs.getBigDecimal("precio_estudiante"));
        f.setCreadoPor(rs.getInt("creado_por"));
        return f;
    }
}
