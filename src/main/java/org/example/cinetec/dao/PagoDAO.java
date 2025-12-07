package org.example.cinetec.dao;

import org.example.cinetec.models.PagoModel;
import org.example.cinetec.models.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PagoDAO {

    public PagoModel findById(int id) throws SQLException {
        String sql = "SELECT id_pago, id_reserva, tipo_pago, titular_tarjeta, digitos4, fecha_pago FROM pagos WHERE id_pago = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<PagoModel> findAll() throws SQLException {
        String sql = "SELECT id_pago, id_reserva, tipo_pago, titular_tarjeta, digitos4, fecha_pago FROM pagos";
        List<PagoModel> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public boolean insert(PagoModel p) throws SQLException {
        String sql = "INSERT INTO pagos (id_reserva, tipo_pago, titular_tarjeta, digitos4) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getIdReserva());
            ps.setString(2, p.getTipoPago());
            ps.setString(3, p.getTitularTarjeta());
            ps.setString(4, p.getDigitos4());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM pagos WHERE id_pago = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private PagoModel mapRow(ResultSet rs) throws SQLException {
        PagoModel p = new PagoModel();
        p.setIdPago(rs.getInt("id_pago"));
        p.setIdReserva(rs.getInt("id_reserva"));
        p.setTipoPago(rs.getString("tipo_pago"));
        p.setTitularTarjeta(rs.getString("titular_tarjeta"));
        p.setDigitos4(rs.getString("digitos4"));
        Timestamp ts = rs.getTimestamp("fecha_pago");
        if (ts != null) p.setFechaPago(ts.toLocalDateTime());
        return p;
    }
}