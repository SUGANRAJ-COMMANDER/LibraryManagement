package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/Register")
public class Register extends HttpServlet {

    /**
	 *
	 */
	private static final long serialVersionUID = 1L;
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/library";
    private static final String JDBC_USERNAME = "root";
    private static final String JDBC_PASSWORD = "mypass123";

    private static Connection getConnection() {
        Connection connection1 = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection1 = DriverManager.getConnection(JDBC_URL, JDBC_USERNAME, JDBC_PASSWORD);
            System.out.println("Database connection in register is successful!");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Failed to connect to the database.");
        }
        return connection1;
    }


    private boolean registerUser(int rollno,String name,int year,String phno, String password) {
        boolean isSuccess = false;
        String sql = "INSERT INTO student ( rollno,name,year,phone_no,password) VALUES (?, ?, ? ,? ,?)";

        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {


            pstmt.setString(2, name);
            pstmt.setString(5, password);
            pstmt.setInt(1, rollno);
            pstmt.setInt(3, year);
            pstmt.setString(4, phno);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted.");

            if (rowsAffected > 0) {
                isSuccess = true;
                System.out.println(rowsAffected + " row(s) inserted.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    @Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String name = request.getParameter("name");
        String phno = request.getParameter("phno");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirm-password");
        String yearstr = request.getParameter("year");
        String rollnoStr = request.getParameter("rollno");
        int rollno = 0;
        int year = 0;
        if (rollnoStr != null && !rollnoStr.isEmpty() && yearstr != null && !yearstr.isEmpty()) {
            try {
                rollno = Integer.parseInt(rollnoStr);
                year = Integer.parseInt(rollnoStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid roll number format: " + rollnoStr);
            }
        } else {
            System.out.println("Roll number is missing or empty.");
        }

        if (password.equals(confirmPassword)) {
            boolean isRegistered = registerUser(rollno,name,year,phno,password);

            if (isRegistered) {
                response.sendRedirect("login.jsp");
            } else {
                response.sendRedirect("register.jsp?error=Registration failed");
            }
        } else {
            response.sendRedirect("register.jsp?error=Passwords do not match");
        }
    }
}
