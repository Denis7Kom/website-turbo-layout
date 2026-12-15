package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centralized provider for database connections.
 *
 * Tomcat 9 compatible: this class does not depend on jakarta.*.
 * All DAO classes should obtain MySQL connections only through this class.
 *
 * Credentials are never stored in the code. Each setting is read from a JVM
 * system property first (for example -Dvibeshop.db.password=...), then from an
 * environment variable: VIBESHOP_DB_URL (optional), VIBESHOP_DB_USER and
 * VIBESHOP_DB_PASSWORD.
 */
public final class DataSourceProvider {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/vibeshop"
            + "?useSSL=false"
            + "&serverTimezone=Europe/Rome"
            + "&allowPublicKeyRetrieval=true"
            + "&characterEncoding=UTF-8";

    private static final String URL = setting("vibeshop.db.url", "VIBESHOP_DB_URL", DEFAULT_URL);
    private static final String USER = setting("vibeshop.db.user", "VIBESHOP_DB_USER", null);
    private static final String PASSWORD = setting("vibeshop.db.password", "VIBESHOP_DB_PASSWORD", null);

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("MySQL JDBC Driver not found: " + e.getMessage());
        }
    }

    private DataSourceProvider() {
        // Utility class: do not instantiate.
    }

    public static Connection getConnection() throws SQLException {
        if (USER == null || PASSWORD == null) {
            throw new SQLException("Database credentials are not configured: set VIBESHOP_DB_USER and "
                    + "VIBESHOP_DB_PASSWORD (or -Dvibeshop.db.user / -Dvibeshop.db.password).");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String setting(String property, String envVar, String fallback) {
        String value = System.getProperty(property);
        if (value == null || value.isEmpty()) {
            value = System.getenv(envVar);
        }
        return (value == null || value.isEmpty()) ? fallback : value;
    }
}
