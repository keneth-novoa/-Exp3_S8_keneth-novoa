package com.cinemagenta.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/cineMagenta?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";  // tu clave real
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public static void test() {
        try (Connection ignored = getConnection()) {
            System.out.println("Conexión: Ok");
        } catch (SQLException e) {
            System.out.println("No se pudo establecer la conexión: " + e.getMessage());
        }
    }
} 
