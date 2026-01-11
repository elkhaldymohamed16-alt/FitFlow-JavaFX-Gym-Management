package com.fitflow.config;

public class AppConfig {
    public static final String APP_NAME = "FitFlow Gym Management";
    public static final String CSV_FILE_PATH = "members.csv";
    
    // Database configuration
    public static final String DB_BASE_URL = "jdbc:postgresql://localhost:5432/";
    public static final String DB_NAME = "fitflow_db";
    public static final String DB_URL = DB_BASE_URL + DB_NAME;
    public static final String DB_USER = "postgres";
    public static final String DB_PASSWORD = "your_password_here"; // Change this to your PostgreSQL password
    
    // HikariCP Settings
    public static final int DB_MIN_IDLE = 5;
    public static final int DB_MAX_POOL_SIZE = 10;
    public static final long DB_IDLE_TIMEOUT = 600000;
}
