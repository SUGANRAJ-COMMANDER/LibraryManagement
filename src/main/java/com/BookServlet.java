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

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mypass123";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String searchQuery = request.getParameter("query");
        String sql;

        try (PrintWriter out = response.getWriter()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                System.out.println("Database connected successfully");

                if (searchQuery != null && !searchQuery.trim().isEmpty()) {
                    sql = "SELECT * FROM book WHERE LOWER(title) LIKE LOWER(?)";
                } else {
                    sql = "SELECT * FROM book";
                }

                PreparedStatement stmt = conn.prepareStatement(sql);

                if (searchQuery != null && !searchQuery.trim().isEmpty()) {
                    stmt.setString(1, "%" + searchQuery.trim() + "%");
                }

                ResultSet rs = stmt.executeQuery();

                StringBuilder json = new StringBuilder();
                json.append("[");

                boolean hasResults = false;
                while (rs.next()) {
                    json.append("{")
                        .append("\"id\":").append(rs.getInt("id")).append(",")
                        .append("\"title\":\"").append(rs.getString("title")).append("\",")
                        .append("\"author\":\"").append(rs.getString("author")).append("\",")
                        .append("\"available\":").append(rs.getInt("available"))
                        .append("},");
                    hasResults = true;
                }

                if (hasResults && json.charAt(json.length() - 1) == ',') {
                    json.deleteCharAt(json.length() - 1);
                }

                json.append("]");
                out.print(json.toString());

            } catch (Exception e) {
                e.printStackTrace();
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                out.print("{\"error\":\"Database error.\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String bookIdStr = req.getParameter("bookId");


        try (PrintWriter out = resp.getWriter()) {
            if (bookIdStr == null || bookIdStr.trim().isEmpty()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"message\":\"Book ID is required.\"}");
                return;
            }

            int bookId = Integer.parseInt(bookIdStr);

            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                conn.setAutoCommit(false); // Begin transaction

                try {
                    // Lock the row for update
                    String username = (String) req.getSession().getAttribute("username");
                    int studentRegNo = 0;
                    int stdId = 0;
                    int bookCount = 0;

                    String regNoQuery = "SELECT id,rollno, bookcount FROM library.student WHERE name = ?";
                    try (PreparedStatement regNoStmt = conn.prepareStatement(regNoQuery)) {
                        regNoStmt.setString(1, username);

                        try (ResultSet rs1 = regNoStmt.executeQuery()) {
                            if (rs1.next()) {
                                studentRegNo = rs1.getInt("rollno");
                                stdId = rs1.getInt("id");                               bookCount = rs1.getInt("bookcount");
                                System.out.println("Student rollno: " + studentRegNo);
                                System.out.println("Current book count for student: " + bookCount);
                                if (bookCount >= 3) {
                                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                                    out.print("{\"message\":\"You have already requested 3 books. You cannot request more.\"}");
                                    return;
                                }
                            }
                        }
                    }

                    String checkAvailabilityQuery = "SELECT available FROM book WHERE id = ?";
                    try (PreparedStatement checkStmt = conn.prepareStatement(checkAvailabilityQuery)) {
                        checkStmt.setInt(1, bookId);

                        try (ResultSet rs = checkStmt.executeQuery()) {
                            if (rs.next()) {
                                int availability = rs.getInt("available");

                                if (availability == 1) {
                                	String inserter ="INSERT INTO request(student_id,book_id,request_date) VALUES(?,?,CURDATE())";
                                	try (PreparedStatement updateStmt1 = conn.prepareStatement(inserter)) {
                                		updateStmt1.setInt(1, stdId);
                                		updateStmt1.setInt(2, bookId);
                                        updateStmt1.executeUpdate();

                                	}
                                    // Update availability to 0 (issued)
                                    String updateQuery = "UPDATE book SET available = 0 WHERE id = ?";
                                    try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                                        updateStmt.setInt(1, bookId);
                                        updateStmt.executeUpdate();
                                    }



                                    // Increment the student's book count
                                    String updateStudentQuery = "UPDATE student SET bookcount = bookcount + 1 WHERE rollno = ?";
                                    try (PreparedStatement updateStudentStmt = conn.prepareStatement(updateStudentQuery)) {
                                        updateStudentStmt.setInt(1, studentRegNo);
                                        int rowsAffected = updateStudentStmt.executeUpdate();

                                        System.out.println("Rows affected by bookcount update: " + rowsAffected);
                                    }

                                    conn.commit(); // Commit the transaction
                                    resp.setStatus(HttpServletResponse.SC_OK);
                                    out.print("{\"message\":\"Book issued successfully.\"}");
                                } else {
                                    // Book is not available
                                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                                    out.print("{\"message\":\"Book is not available.\"}");
                                }
                            } else {
                                // Book ID does not exist
                                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                                out.print("{\"message\":\"Book not found.\"}");
                            }
                        }
                    }

                } catch (Exception e) {
                    conn.rollback();
                    e.printStackTrace();
                    resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    out.print("{\"message\":\"Transaction failed.\"}");
                }
            } catch (Exception e) {
                e.printStackTrace();
                resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                out.print("{\"message\":\"Database connection failed.\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
