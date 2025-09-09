package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.time.LocalDate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ReturnBookServlet")
public class ReturnBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mypass123";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String transactionIdStr = request.getParameter("transactionId");

        try (PrintWriter out = response.getWriter()) {
            if (transactionIdStr == null || transactionIdStr.trim().isEmpty()) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"success\": false, \"message\": \"Transaction ID is required.\"}");
                return;
            }

            int transactionId = Integer.parseInt(transactionIdStr);
            LocalDate currentDate = LocalDate.now();

            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                conn.setAutoCommit(false); // Start transaction

                // Get student ID and book ID from transaction
                String getTransactionQuery = "SELECT student_id, book_id FROM transaction WHERE id = ?";
                int studentId = 0, bookId = 0;

                try (PreparedStatement stmt = conn.prepareStatement(getTransactionQuery)) {
                    stmt.setInt(1, transactionId);
                    var rs = stmt.executeQuery();
                    if (rs.next()) {
                        studentId = rs.getInt("student_id");
                        bookId = rs.getInt("book_id");
                    } else {
                        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        out.print("{\"success\": false, \"message\": \"Transaction not found.\"}");
                        return;
                    }
                }

                // Update return date in transaction table
                String updateTransactionQuery = "UPDATE transaction SET return_date = ? WHERE id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateTransactionQuery)) {
                    stmt.setDate(1, Date.valueOf(currentDate));
                    stmt.setInt(2, transactionId);
                    stmt.executeUpdate();
                }

                // Decrease book count for the student
                String updateStudentQuery = "UPDATE student SET bookcount = bookcount - 1 WHERE id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateStudentQuery)) {
                    stmt.setInt(1, studentId);
                    stmt.executeUpdate();
                }

                // Mark book as available in book table
                String updateBookQuery = "UPDATE book SET available = 1 WHERE id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateBookQuery)) {
                    stmt.setInt(1, bookId);
                    stmt.executeUpdate();
                }

                conn.commit(); // Commit transaction
                response.setStatus(HttpServletResponse.SC_OK);
                out.print("{\"success\": true, \"return_date\": \"" + currentDate + "\"}");
            } catch (Exception e) {
                e.printStackTrace();
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                out.print("{\"success\": false, \"message\": \"Database error.\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
