package org.example.cinetec.dao;

import org.example.cinetec.models.AdminModel;
import org.example.cinetec.models.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    public AdminModel findById(int id) throws SQLException {
        String sql = "SELECT * FROM admins WHERE id_admin = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }

        return null;
    }

    public List<AdminModel> findAll() throws SQLException {
        String sql = "SELECT * FROM admins";
        List<AdminModel> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(mapRow(rs));
        }

        return list;
    }

    public boolean insert(AdminModel admin) throws SQLException {
        if (existsByUsername(admin.getUsername())) {
            return false;
        }

        String sql = """
            INSERT INTO admins (username, password_admin, nombre_admin)
            VALUES (?, ?, ?)
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, admin.getUsername());
            ps.setString(2, admin.getPasswordAdmin());
            ps.setString(3, admin.getNombreAdmin());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean existsByUsername(String username) throws SQLException {
        String sql = "SELECT COUNT(*) FROM admins WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public boolean update(AdminModel admin) throws SQLException {
        String sql = """
            UPDATE admins SET
                username = ?, password_admin = ?, nombre_admin = ?
            WHERE id_admin = ?
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, admin.getUsername());
            ps.setString(2, admin.getPasswordAdmin());
            ps.setString(3, admin.getNombreAdmin());
            ps.setInt(4, admin.getIdAdmin());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM admins WHERE id_admin = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public AdminModel loginAdmin(String username, String passwordHash) throws SQLException {
        String sql = "SELECT * FROM admins WHERE username = ? AND password_admin = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }

        return null;
    }

    private AdminModel mapRow(ResultSet rs) throws SQLException {
        return new AdminModel(
                rs.getInt("id_admin"),
                rs.getString("username"),
                rs.getString("password_admin"),
                rs.getString("nombre_admin")
        );
    }
}
