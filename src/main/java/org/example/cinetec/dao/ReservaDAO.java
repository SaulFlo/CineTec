package org.example.cinetec.dao;

import org.example.cinetec.models.ReservaModel;
import org.example.cinetec.models.database.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    public ReservaModel findById(int id) throws SQLException {
        String sql = "SELECT id_reserva, id_usuario, id_funcion, id_asiento, creada_en FROM reservas WHERE id_reserva = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<ReservaModel> findAll() throws SQLException {
        String sql = "SELECT id_reserva, id_usuario, id_funcion, id_asiento, creada_en FROM reservas";
        List<ReservaModel> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public List<ReservaModel> findByFuncion(int idFuncion) throws SQLException {
        String sql = "SELECT id_reserva, id_usuario, id_funcion, id_asiento, creada_en FROM reservas WHERE id_funcion = ?";
        List<ReservaModel> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idFuncion);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    public boolean insert(ReservaModel r) throws SQLException {
        String sql = "INSERT INTO reservas (id_usuario, id_funcion, id_asiento) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getIdUsuario());
            ps.setInt(2, r.getIdFuncion());
            ps.setInt(3, r.getIdAsiento());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM reservas WHERE id_reserva = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private ReservaModel mapRow(ResultSet rs) throws SQLException {
        ReservaModel r = new ReservaModel();
        r.setIdReserva(rs.getInt("id_reserva"));
        r.setIdUsuario(rs.getInt("id_usuario"));
        r.setIdFuncion(rs.getInt("id_funcion"));
        r.setIdAsiento(rs.getInt("id_asiento"));
        Timestamp ts = rs.getTimestamp("creada_en");
        if (ts != null) r.setCreadaEn(ts.toLocalDateTime());
        return r;
    }
}

