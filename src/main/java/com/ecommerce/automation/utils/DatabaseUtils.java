package com.ecommerce.automation.utils;

import com.ecommerce.automation.exceptions.FrameworkException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseUtils {
    
    private static Connection connection;
    private static final String DB_URL = ConfigReader.getProperty("db.url");
    private static final String DB_USERNAME = ConfigReader.getProperty("db.username");
    private static final String DB_PASSWORD = ConfigReader.getProperty("db.password");
    
    public static void establishConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                LogManager.info("Database connection established successfully");
            }
        } catch (Exception e) {
            LogManager.error("Failed to establish database connection: " + e.getMessage());
            throw new FrameworkException("Database connection failed: " + e.getMessage());
        }
    }
    
    public static ResultSet executeQuery(String query) {
        try {
            establishConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            LogManager.info("Query executed successfully: " + query);
            return resultSet;
        } catch (SQLException e) {
            LogManager.error("Query execution failed: " + query + " - " + e.getMessage());
            throw new FrameworkException("Query execution failed: " + e.getMessage());
        }
    }
    
    public static int executeUpdate(String query) {
        try {
            establishConnection();
            Statement statement = connection.createStatement();
            int rowsAffected = statement.executeUpdate(query);
            LogManager.info("Update query executed successfully. Rows affected: " + rowsAffected);
            return rowsAffected;
        } catch (SQLException e) {
            LogManager.error("Update query execution failed: " + query + " - " + e.getMessage());
            throw new FrameworkException("Update query execution failed: " + e.getMessage());
        }
    }
    
    public static List<Map<String, Object>> getQueryResults(String query) {
        List<Map<String, Object>> results = new ArrayList<>();
        try {
            ResultSet resultSet = executeQuery(query);
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (resultSet.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    Object columnValue = resultSet.getObject(i);
                    row.put(columnName, columnValue);
                }
                results.add(row);
            }
            LogManager.info("Retrieved " + results.size() + " rows from query");
        } catch (SQLException e) {
            LogManager.error("Failed to get query results: " + e.getMessage());
            throw new FrameworkException("Query results retrieval failed: " + e.getMessage());
        }
        return results;
    }
    
    public static String getSingleValue(String query) {
        try {
            ResultSet resultSet = executeQuery(query);
            if (resultSet.next()) {
                String value = resultSet.getString(1);
                LogManager.info("Retrieved single value: " + value);
                return value;
            } else {
                LogManager.warn("No results found for query: " + query);
                return null;
            }
        } catch (SQLException e) {
            LogManager.error("Failed to get single value: " + e.getMessage());
            throw new FrameworkException("Single value retrieval failed: " + e.getMessage());
        }
    }
    
    public static boolean verifyDataExists(String tableName, String condition) {
        try {
            String query = "SELECT COUNT(*) FROM " + tableName + " WHERE " + condition;
            String count = getSingleValue(query);
            boolean exists = Integer.parseInt(count) > 0;
            LogManager.info("Data exists verification: " + exists + " for condition: " + condition);
            return exists;
        } catch (Exception e) {
            LogManager.error("Data existence verification failed: " + e.getMessage());
            return false;
        }
    }
    
    public static void insertTestData(String tableName, Map<String, Object> data) {
        try {
            StringBuilder columns = new StringBuilder();
            StringBuilder values = new StringBuilder();
            
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                if (columns.length() > 0) {
                    columns.append(", ");
                    values.append(", ");
                }
                columns.append(entry.getKey());
                values.append("'").append(entry.getValue()).append("'");
            }
            
            String query = "INSERT INTO " + tableName + " (" + columns + ") VALUES (" + values + ")";
            executeUpdate(query);
            LogManager.info("Test data inserted successfully into table: " + tableName);
        } catch (Exception e) {
            LogManager.error("Failed to insert test data: " + e.getMessage());
            throw new FrameworkException("Test data insertion failed: " + e.getMessage());
        }
    }
    
    public static void cleanupTestData(String tableName, String condition) {
        try {
            String query = "DELETE FROM " + tableName + " WHERE " + condition;
            int rowsDeleted = executeUpdate(query);
            LogManager.info("Cleanup completed. Rows deleted: " + rowsDeleted);
        } catch (Exception e) {
            LogManager.error("Failed to cleanup test data: " + e.getMessage());
        }
    }
    
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                LogManager.info("Database connection closed successfully");
            }
        } catch (SQLException e) {
            LogManager.error("Failed to close database connection: " + e.getMessage());
        }
    }
    
    public static boolean isConnectionValid() {
        try {
            return connection != null && !connection.isClosed() && connection.isValid(5);
        } catch (SQLException e) {
            LogManager.error("Connection validation failed: " + e.getMessage());
            return false;
        }
    }
}
