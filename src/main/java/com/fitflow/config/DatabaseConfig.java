package com.fitflow.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import com.fitflow.util.DatabaseInitializer;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConfig {
    private static HikariDataSource dataSource;

    static {
        try {
            // Ensure database and schema exist before initializing HikariCP
            DatabaseInitializer.initialize();

            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(AppConfig.DB_URL);
            config.setUsername(AppConfig.DB_USER);
            config.setPassword(AppConfig.DB_PASSWORD);
            config.setMinimumIdle(AppConfig.DB_MIN_IDLE);
            config.setMaximumPoolSize(AppConfig.DB_MAX_POOL_SIZE);
            config.setIdleTimeout(AppConfig.DB_IDLE_TIMEOUT);
            config.addDataSourceProperty("cachePrepStmts", "true");
            config.addDataSourceProperty("prepStmtCacheSize", "250");
            config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

            dataSource = new HikariDataSource(config);
        } catch (Exception e) {
            System.err.println("Critical Error: Could not initialize database pool.");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("DataSource is not initialized");
        }
        return dataSource.getConnection();
    }

    public static void closeDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}
