package org.example.cinetec.dao;

import org.example.cinetec.models.AsientoModel;
import org.example.cinetec.models.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsientoDAO {

    public AsientoModel findById(int id) throws SQLException {
        String sql = "SELECT id_asiento, id_sala, fila, codigo, created_at FROM asientos WHERE id_asiento = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<AsientoModel> findBySala(int idSala) throws SQLException {
        String sql = "SELECT id_asiento, id_sala, fila, codigo, created_at FROM asientos WHERE id_sala = ? ORDER BY fila, codigo";
        List<AsientoModel> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSala);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<AsientoModel> findAll() throws SQLException {
        String sql = "SELECT id_asiento, id_sala, fila, codigo, created_at FROM asientos";
        List<AsientoModel> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public boolean insert(AsientoModel a) throws SQLException {
        String sql = "INSERT INTO asientos (id_sala, fila, codigo) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getIdSala());
            ps.setString(2, a.getFila());
            ps.setString(3, a.getCodigo());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(AsientoModel a) throws SQLException {
        String sql = "UPDATE asientos SET id_sala=?, fila=?, codigo=? WHERE id_asiento=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getIdSala());
            ps.setString(2, a.getFila());
            ps.setString(3, a.getCodigo());
            ps.setInt(4, a.getIdAsiento());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM asientos WHERE id_asiento = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private AsientoModel mapRow(ResultSet rs) throws SQLException {
        AsientoModel a = new AsientoModel();
        a.setIdAsiento(rs.getInt("id_asiento"));
        a.setIdSala(rs.getInt("id_sala"));
        a.setFila(rs.getString("fila"));
        a.setCodigo(rs.getString("codigo"));
        return a;
    }
}
