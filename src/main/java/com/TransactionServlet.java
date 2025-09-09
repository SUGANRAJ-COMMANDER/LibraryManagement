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

@WebServlet("/TransactionServlet")
public class TransactionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mypass123";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (PrintWriter out = response.getWriter()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String sql = "SELECT * FROM transaction";
                try (PreparedStatement stmt = conn.prepareStatement(sql);
                     ResultSet rs = stmt.executeQuery()) {

                    StringBuilder json = new StringBuilder();
                    json.append("[");

                    boolean first = true;
                    while (rs.next()) {
                        if (!first) {
                            json.append(",");
                        }
                        first = false;

                        json.append("{")
                            .append("\"id\":").append(rs.getInt("id")).append(",")
                            .append("\"student_id\":").append(rs.getInt("student_id")).append(",")
                            .append("\"book_id\":").append(rs.getInt("book_id")).append(",")
                            .append("\"issue_date\":\"").append(rs.getDate("issue_date")).append("\",")
                            .append("\"return_date\":")
                            .append(rs.getDate("return_date") != null ? "\"" + rs.getDate("return_date") + "\"" : "null")
                            .append(",")
                            .append("\"fine\":").append(rs.getBigDecimal("fine"))
                            .append("}");
                    }

                    json.append("]");
                    out.print(json.toString());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            try (PrintWriter out = response.getWriter()) {
                out.print("{\"message\": \"Database error.\"}");
            }
        }
    }
}
