package org.example.cinetec.dao;

import org.example.cinetec.models.UsuarioModel;
import org.example.cinetec.models.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public UsuarioModel findById(int id) throws SQLException {
        String sql = "SELECT id_usuario, email_usuario, nombre_usuario, fecha_nacimiento, password_usuario, created_at FROM usuarios WHERE id_usuario = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<UsuarioModel> findAll() throws SQLException {
        String sql = "SELECT id_usuario, email_usuario, nombre_usuario, fecha_nacimiento, password_usuario, created_at FROM usuarios";
        List<UsuarioModel> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public boolean insert(UsuarioModel usuario) {
        String sql = "INSERT INTO usuarios (email_usuario, nombre_usuario, fecha_nacimiento, password_usuario) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario.getEmailUsuario());
            ps.setString(2, usuario.getNombreUsuario());
            ps.setDate(3, Date.valueOf(usuario.getFechaNacimiento()));
            ps.setString(4, usuario.getPasswordUsuario());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(UsuarioModel u) throws SQLException {
        String sql = "UPDATE usuarios SET email_usuario=?, nombre_usuario=?, fecha_nacimiento=?, password_usuario=? WHERE id_usuario=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getEmailUsuario());
            ps.setString(2, u.getNombreUsuario());
            ps.setDate(3, u.getFechaNacimiento() == null ? null : Date.valueOf(u.getFechaNacimiento()));
            ps.setString(4, u.getPasswordUsuario());
            ps.setInt(5, u.getIdUsuario());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private UsuarioModel mapRow(ResultSet rs) throws SQLException {
        UsuarioModel u = new UsuarioModel();
        u.setIdUsuario(rs.getInt("id_usuario"));
        u.setEmailUsuario(rs.getString("email_usuario"));
        u.setNombreUsuario(rs.getString("nombre_usuario"));
        Date d = rs.getDate("fecha_nacimiento");
        if (d != null) u.setFechaNacimiento(d.toLocalDate());
        u.setPasswordUsuario(rs.getString("password_usuario"));
        return u;
    }

    public UsuarioModel loginUsuario(String identificador, String passwordHash) {
        String sql = "SELECT * FROM usuarios WHERE (email_usuario = ? OR nombre_usuario = ?) AND password_usuario = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, identificador);
            ps.setString(2, identificador);
            ps.setString(3, passwordHash);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean existeEmail(String email) {
        String sql = "SELECT id_usuario FROM usuarios WHERE email_usuario = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
