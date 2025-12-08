package org.example.cinetec.dao;

import org.example.cinetec.models.sala.SalaModel;
import org.example.cinetec.models.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalaDAO {

    private final Connection connection;

    public SalaDAO() throws SQLException {
        this.connection = DatabaseConnection.getConnection();
    }

    public SalaModel findById(int id) throws SQLException {
        String sql = "SELECT * FROM salas WHERE id_sala = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);

        ResultSet rs = stmt.executeQuery();
        if (!rs.next()) return null;

        return buildFromRS(rs);
    }

    public List<SalaModel> findAll() throws SQLException {
        String sql = "SELECT * FROM salas";
        PreparedStatement stmt = connection.prepareStatement(sql);

        ResultSet rs = stmt.executeQuery();
        List<SalaModel> lista = new ArrayList<>();

        while (rs.next()) {
            lista.add(buildFromRS(rs));
        }

        return lista;
    }

    public int insert(SalaModel sala) throws SQLException {
        String sql = """
            INSERT INTO salas (id_sala, nombre_sala, tipo_sala)
            VALUES (?, ?, ?)
        """;

        PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        stmt.setInt(1, sala.getIdSala());
        stmt.setString(2, sala.getNombreSala());
        stmt.setString(3, sala.getTipoSala());

        stmt.executeUpdate();

        ResultSet keys = stmt.getGeneratedKeys();
        if (keys.next()) return keys.getInt(1);

        return -1;
    }

    public boolean update(SalaModel sala) throws SQLException {
        String sql = """
            UPDATE salas SET
            nombre_sala = ?, tipo_sala = ?
            WHERE id_sala = ?
        """;

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setString(1, sala.getNombreSala());
        stmt.setString(2, sala.getTipoSala());
        stmt.setInt(3, sala.getIdSala());

        return stmt.executeUpdate() > 0;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM salas WHERE id_sala = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, id);

        return stmt.executeUpdate() > 0;
    }

    private SalaModel buildFromRS(ResultSet rs) throws SQLException {
        SalaModel sala = new SalaModel();
        sala.setIdSala(rs.getInt("id_sala"));
        sala.setNombreSala(rs.getString("nombre_sala"));
        sala.setTipoSala(rs.getString("tipo_sala"));
        return sala;
    }

    public boolean existeSala(int id) throws SQLException {
        String sql = "SELECT COUNT(*) FROM salas WHERE id_sala = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}
