package com.ibik.pbo.Pembelajaran;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionDB {
    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5433/postgres";

    private ConnectionDB() {
    }

    public static Connection getConnection() throws SQLException {
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new SQLException("Set DB_USER and DB_PASSWORD before starting the application.");
        }

        String url = System.getenv().getOrDefault("DB_URL", DEFAULT_URL);
        return DriverManager.getConnection(url, username, password);
    }
}
