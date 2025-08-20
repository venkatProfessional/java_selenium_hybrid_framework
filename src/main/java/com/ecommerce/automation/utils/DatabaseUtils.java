package com.ecommerce.automation.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseUtils {
    private static Connection connection;

    // Function 1: Connect to DB
    public static void connectToDb() {
        try {
            String url = System.getenv("DB_URL"); // From .env
            String user = System.getenv("DB_USER");
            String pass = System.getenv("DB_PASS");
            connection = DriverManager.getConnection(url, user, pass);
            LogManager.info("Connected to DB: " + url);
        } catch (Exception e) {
            LogManager.error("DB connection failed", e);
        }
    }

    // Function 2: Execute query and get result
    public static ResultSet executeQuery(String query) {
        try {
            Statement stmt = connection.createStatement();
            LogManager.info("Executing query: " + query);
            return stmt.executeQuery(query);
        } catch (Exception e) {
            LogManager.error("Query execution failed", e);
            return null;
        }
    }

    // Function 3: Close connection
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                LogManager.info("DB connection closed");
            }
        } catch (Exception e) {
            LogManager.error("Failed to close DB", e);
        }
    }
}