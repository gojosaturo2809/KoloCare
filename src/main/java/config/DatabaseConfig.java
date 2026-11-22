package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    private static final String URL =
            System.getenv().getOrDefault("KOLOCARE_DB_URL", "jdbc:postgresql://127.0.0.1:5432/kolocare");

    private static final String USER =
            System.getenv().getOrDefault("KOLOCARE_DB_USER", "postgres");

    private static final String PASSWORD =
            System.getenv().getOrDefault("KOLOCARE_DB_PASSWORD", "");

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "Le driver PostgreSQL n'est pas visible par l'application",
                    e
            );
        }

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}