package com.fitflow.util;

import com.fitflow.config.AppConfig;
import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.stream.Collectors;

// utility class to initialize database
public class DatabaseInitializer {

    public static void initialize() throws Exception {
        // create database if not exists
        createDatabaseIfNotExists();

        // initialize schema
        initializeSchema();
    }

    // create database if it doesn't exist
    private static void createDatabaseIfNotExists() throws Exception {
        // connect to postgres system database
        String url = AppConfig.DB_BASE_URL + "postgres";
        try (Connection conn = DriverManager.getConnection(url, AppConfig.DB_USER, AppConfig.DB_PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            ResultSet rs = stmt.executeQuery("SELECT 1 FROM pg_database WHERE datname = '" + AppConfig.DB_NAME + "'");
            if (!rs.next()) {
                System.out.println("Database '" + AppConfig.DB_NAME + "' does not exist. Creating...");
                stmt.executeUpdate("CREATE DATABASE " + AppConfig.DB_NAME);
                System.out.println("Database created successfully.");
            }
        }
    }

    // create tables from schema file
    private static void initializeSchema() throws Exception {
        try (Connection conn = DriverManager.getConnection(AppConfig.DB_URL, AppConfig.DB_USER, AppConfig.DB_PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            // Check if essential tables exist
            boolean membersExist = conn.getMetaData().getTables(null, null, "members", null).next();
            boolean usersExist = conn.getMetaData().getTables(null, null, "users", null).next();
            
            if (!membersExist || !usersExist) {
                System.out.println("Initializing/Updating database schema from schema.sql...");
                try (BufferedReader reader = new BufferedReader(new FileReader("schema.sql"))) {
                    String sql = reader.lines().collect(Collectors.joining("\n"));
                    // Simple split by semicolon for multiple statements
                    // Note: This might need more robust parsing if schema.sql gets complex
                    for (String statement : sql.split(";")) {
                        if (!statement.trim().isEmpty()) {
                            stmt.execute(statement);
                        }
                    }
                }
                System.out.println("Schema initialized successfully.");
            }
        }
    }
}
