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

@WebServlet("/requestDetails")
public class RequestDetailsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mypass123";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String sql = "SELECT * FROM library.request";
        try (PrintWriter out = response.getWriter()) {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                System.out.println("Database connected successfully in admin");
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                StringBuilder json = new StringBuilder();
                json.append("[");

                boolean hasResults = false;
                while (rs.next()) {
                    json.append("{")
                        .append("\"serialNo\":").append(rs.getInt("id")).append(",")
                        .append("\"studentId\":\"").append(rs.getString("student_id")).append("\",")
                        .append("\"bookId\":\"").append(rs.getString("book_id")).append("\",")
                        .append("\"requestDate\":\"").append(rs.getDate("request_date")).append("\",")
                        .append("\"accept\":").append(rs.getInt("accept"))
                        .append("},");
                    hasResults = true;
                }

                if (hasResults && json.charAt(json.length() - 1) == ',') {
                    json.deleteCharAt(json.length() - 1); // Remove the trailing comma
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
}
