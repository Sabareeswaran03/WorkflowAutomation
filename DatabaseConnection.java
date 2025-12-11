package com.workflow;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
            		"jdbc:mysql://localhost:3306/workflowdb",
                "root",
                "Sabari@123" 
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public static void main(String[] args) {
        Connection con = DatabaseConnection.getConnection();
        if (con != null) {
            System.out.println("Connection Successful!");
        } else {
            System.out.println("Connection Failed!");
        }
    }

}

