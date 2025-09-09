package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/rejectRequest")
public class RejectRequestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mypass123";

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String serialNoStr = request.getParameter("serialNo");

        try (PrintWriter out = response.getWriter()) {
            if (serialNoStr == null || serialNoStr.trim().isEmpty()) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"message\": \"Request ID is required.\"}");
                return;
            }

            int requestId = Integer.parseInt(serialNoStr);

            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                conn.setAutoCommit(false); // Start a transaction

                // Get student ID and book ID from the request table for the given request ID
                String getRequestQuery = "SELECT student_id, book_id FROM request WHERE id = ?";
                try (PreparedStatement getRequestStmt = conn.prepareStatement(getRequestQuery)) {
                    getRequestStmt.setInt(1, requestId);

                    try (var rs = getRequestStmt.executeQuery()) {
                        if (rs.next()) {
                            int studentId = rs.getInt("student_id");
                            int bookId = rs.getInt("book_id");

                            // Update the book availability back to 1 (available)
                            String updateBookQuery = "UPDATE book SET available = 1 WHERE id = ?";
                            try (PreparedStatement updateBookStmt = conn.prepareStatement(updateBookQuery)) {
                                updateBookStmt.setInt(1, bookId);
                                updateBookStmt.executeUpdate();
                            }

                            // Decrease the book count for the student
                            String updateStudentQuery = "UPDATE student SET bookcount = bookcount - 1 WHERE id = ?";
                            try (PreparedStatement updateStudentStmt = conn.prepareStatement(updateStudentQuery)) {
                                updateStudentStmt.setInt(1, studentId);
                                updateStudentStmt.executeUpdate();
                            }

                            // Optionally, delete the request from the request table (mark as rejected)
                            String deleteRequestQuery = "DELETE FROM request WHERE id = ?";
                            try (PreparedStatement deleteRequestStmt = conn.prepareStatement(deleteRequestQuery)) {
                                deleteRequestStmt.setInt(1, requestId);
                                deleteRequestStmt.executeUpdate();
                            }

                            // Commit the transaction
                            conn.commit();

                            response.setStatus(HttpServletResponse.SC_OK);
                            out.print("{\"message\": \"Request rejected and book count updated.\"}");
                        } else {
                            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                            out.print("{\"message\": \"Request not found.\"}");
                        }
                    }
                } catch (Exception e) {
                    conn.rollback();
                    e.printStackTrace();
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    out.print("{\"message\": \"Database error.\"}");
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                out.print("{\"message\": \"Database connection error.\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
