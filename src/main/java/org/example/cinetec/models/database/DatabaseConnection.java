package org.example.cinetec.models.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver MySQL no encontrado", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        DatabaseConfiguration config = DatabaseConfiguration.getInstance();

        return DriverManager.getConnection(
                config.getURL(),
                config.getUSER(),
                config.getPASSWORD()
        );
    }
}