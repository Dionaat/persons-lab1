package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnectionBuilder implements ConnectionBuilder {

    // ВАШИ данные из тестового вывода!
    private static final String URL = "jdbc:postgresql://localhost:5432/artists_gallery";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Diana-t14";  // Ваш пароль из теста

    public DbConnectionBuilder() {
        // Конструктор пустой - больше не нужен!
    }

    @Override
    public Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL Driver not found!", e);
        }
    }
}