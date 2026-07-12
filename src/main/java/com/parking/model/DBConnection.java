package com.parking.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/smart_parking";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found", e);
        }
    }
}
//TEST CONNECTION IN SEPARATE CLASS WITH BELOW
//package com.parking.model;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//
//public class TestConnection {
//    public static void main(String[] args) {
//        try {
//            Connection conn = DBConnection.getConnection();
//            if (conn != null) {
//                System.out.println("✅ Database connected successfully!");
//                conn.close();
//            }
//        } catch (SQLException e) {
//            System.out.println("❌ Connection failed: " + e.getMessage());
//        }
//    }
//}