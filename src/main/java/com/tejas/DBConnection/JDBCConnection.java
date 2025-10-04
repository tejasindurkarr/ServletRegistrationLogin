package com.tejas.DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {
    
    private static final String url = "jdbc:mysql://localhost:3306/servlet";
    private static final String username = "root";
    private static final String password = "root";
    private static final String path = "com.mysql.cj.jdbc.Driver";
    
    public static Connection getDbConnection() {
        
        Connection connection = null;
        try {
            // Load MySQL Driver
            Class.forName(path);
            
            // Establish connection
            connection = DriverManager.getConnection(url, username, password);
            
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        
        return connection;
    }
}
