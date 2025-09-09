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

@WebServlet("/adminRegister")
public class adminRegister extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/library";
    private static final String JDBC_USERNAME = "root";
    private static final String JDBC_PASSWORD = "mypass123";

    private static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(JDBC_URL, JDBC_USERNAME, JDBC_PASSWORD);
            System.out.println("Database connection successful!");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Failed to connect to the database.");
        }
        return connection;
    }

    // Function to Register Student
    private boolean registerUser(int rollno, String name, int year, String phno, String password) {
        boolean isSuccess = false;
        String sql = "INSERT INTO library.student (rollno, name, year, phone_no, password) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, rollno);
            pstmt.setString(2, name);
            pstmt.setInt(3, year);
            pstmt.setString(4, phno);
            pstmt.setString(5, password);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                isSuccess = true;
                System.out.println("Student registered successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    // Function to Delete Student
    private boolean deleteStudent(int rollno) {
        boolean isSuccess = false;
        String sql = "DELETE FROM library.student WHERE rollno = ?";

        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, rollno);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                isSuccess = true;
                System.out.println("Student with rollno " + rollno + " deleted.");
            } else {
                System.out.println("No student found with rollno " + rollno);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    // Function to Update Student
    private boolean updateStudent(int rollno, String name, int year, String phno, String password) {
        boolean isSuccess = false;
        String sql = "UPDATE library.student SET name = ?, year = ?, phone_no = ?, password = ? WHERE rollno = ?";

        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, year);
            pstmt.setString(3, phno);
            pstmt.setString(4, password);
            pstmt.setInt(5, rollno);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                isSuccess = true;
                System.out.println("Student with rollno " + rollno + " updated.");
            } else {
                System.out.println("No student found with rollno " + rollno);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("register".equals(action)) {
            // Student Registration
            String name = request.getParameter("name");
            String phno = request.getParameter("phno");
            String password = request.getParameter("password");
            String yearStr = request.getParameter("year");
            String rollnoStr = request.getParameter("rollno");

            int rollno = 0, year = 0;
            if (rollnoStr != null && !rollnoStr.isEmpty() && yearStr != null && !yearStr.isEmpty()) {
                try {
                    rollno = Integer.parseInt(rollnoStr);
                    year = Integer.parseInt(yearStr);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format.");
                }
            }

            boolean isRegistered = registerUser(rollno, name, year, phno, password);
            if (isRegistered) {
                response.sendRedirect("admin.jsp?success=Student Registered Successfully");
            } else {
                response.sendRedirect("admin.jsp?error=Registration Failed");
            }

        } else if ("delete".equals(action)) {
            // Student Deletion
            String rollnoStr = request.getParameter("rollno");
            int rollno = 0;

            if (rollnoStr != null && !rollnoStr.isEmpty()) {
                try {
                    rollno = Integer.parseInt(rollnoStr);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid roll number format.");
                    response.sendRedirect("admin.jsp?error=Invalid Roll Number Format");
                    return;
                }
            } else {
                System.out.println("Roll number is missing.");
                response.sendRedirect("admin.jsp?error=Missing Roll Number");
                return;
            }

            boolean isDeleted = deleteStudent(rollno);
            if (isDeleted) {
                response.sendRedirect("admin.jsp?success=Student Deleted Successfully");
            } else {
                response.sendRedirect("admin.jsp?error=No Student Found with this Roll Number");
            }

        } else if ("update".equals(action)) {
            // Student Update
            String name = request.getParameter("name");
            String phno = request.getParameter("phno");
            String password = request.getParameter("password");
            String yearStr = request.getParameter("year");
            String rollnoStr = request.getParameter("rollno");

            int rollno = 0, year = 0;
            if (rollnoStr != null && !rollnoStr.isEmpty() && yearStr != null && !yearStr.isEmpty()) {
                try {
                    rollno = Integer.parseInt(rollnoStr);
                    year = Integer.parseInt(yearStr);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format.");
                    response.sendRedirect("admin.jsp?error=Invalid Number Format");
                    return;
                }
            } else {
                System.out.println("Missing values.");
                response.sendRedirect("admin.jsp?error=Missing Required Fields");
                return;
            }

            boolean isUpdated = updateStudent(rollno, name, year, phno, password);
            if (isUpdated) {
                response.sendRedirect("admin.jsp?success=Student Updated Successfully");
            } else {
                response.sendRedirect("admin.jsp?error=Update Failed");
            }
        }
    }
}
