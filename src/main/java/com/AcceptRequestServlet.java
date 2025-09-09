package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/acceptRequest")
public class AcceptRequestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mypass123";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String serialNoStr = request.getParameter("serialNo");

        try (PrintWriter out = response.getWriter()) {
            if (serialNoStr == null || serialNoStr.trim().isEmpty()) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"message\":\"Request ID is required.\"}");
                return;
            }

            int serialNo = Integer.parseInt(serialNoStr);
            Connection conn = null;
            PreparedStatement stmt = null;
            ResultSet rs = null;

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                conn.setAutoCommit(false); // Start transaction

                // Retrieve the request details
                String fetchRequestSQL = "SELECT student_id, book_id, request_date FROM request WHERE id = ?";
                stmt = conn.prepareStatement(fetchRequestSQL);
                stmt.setInt(1, serialNo);
                rs = stmt.executeQuery();

                if (!rs.next()) {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    out.print("{\"message\":\"Request not found.\"}");
                    return;
                }

                int studentId = rs.getInt("student_id");
                int bookId = rs.getInt("book_id");

                // Insert into transaction table
                String insertTransactionSQL = "INSERT INTO transaction (student_id, book_id, issue_date) VALUES (?, ?, CURDATE())";
                PreparedStatement insertStmt = conn.prepareStatement(insertTransactionSQL);
                insertStmt.setInt(1, studentId);
                insertStmt.setInt(2, bookId);
                insertStmt.executeUpdate();

                // Delete from request table
                String deleteRequestSQL = "DELETE FROM request WHERE id = ?";
                PreparedStatement deleteStmt = conn.prepareStatement(deleteRequestSQL);
                deleteStmt.setInt(1, serialNo);
                deleteStmt.executeUpdate();

                conn.commit(); // Commit transaction
                response.setStatus(HttpServletResponse.SC_OK);
                out.print("{\"message\":\"Request accepted and transaction recorded.\"}");

            } catch (Exception e) {
                if (conn != null) {
                    conn.rollback();
                }
                e.printStackTrace();
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                out.print("{\"message\":\"Transaction failed. Try again.\"}");
            } finally {
                if (rs != null) {
					rs.close();
				}
                if (stmt != null) {
					stmt.close();
				}
                if (conn != null) {
					conn.close();
				}
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
