package com.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Central place for database connections. Credentials come from environment
 * variables so they are never stored in source code.
 */
public final class DbConfig {

    private DbConfig() {}

    /** Main application database (users, items, purchases). */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                env("DB_URL", "jdbc:postgresql://localhost:5433/application"),
                env("DB_USER", "postgres"),
                env("DB_PASSWORD", ""));
    }

    /** Database used by the JAAS login module for role-based access. */
    public static Connection getAuthConnection() throws SQLException {
        return DriverManager.getConnection(
                env("AUTH_DB_URL", "jdbc:postgresql://localhost:5433/yugi"),
                env("AUTH_DB_USER", "postgres"),
                env("AUTH_DB_PASSWORD", ""));
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return (value == null || value.isEmpty()) ? fallback : value;
    }
}
