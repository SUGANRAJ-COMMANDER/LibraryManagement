package com;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDatabase {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mypass123";
    public static int ro,ye;
    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("Database connection successful!");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Failed to connect to the database.");
        }
        return connection;
    }
    public static boolean validateUser(User user) {
        boolean isValid = false;
        String query = "SELECT * FROM student WHERE name = ? AND password= ?";

        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                	ro=rs.getInt("rollno");
                	ye=rs.getInt("year");
                    isValid = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return isValid;
        }
        return isValid;
    }

    public static int getRo(){
    	return ro;
    }
    public static int getYe(){
    	return ye;
    }
    public static void main(String[] args) {

    }
}
