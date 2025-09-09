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

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mypass123";

    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (PrintWriter out = response.getWriter()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String sql = "SELECT id, rollno, name, year, phone_no, bookcount FROM student";
                try (PreparedStatement stmt = conn.prepareStatement(sql);
                     ResultSet rs = stmt.executeQuery()) {

                    StringBuilder jsonOutput = new StringBuilder();
                    jsonOutput.append("[");
                    boolean first = true;
                    while (rs.next()) {
                        if (!first) {
                            jsonOutput.append(",");
                        }
                        jsonOutput.append("{\"id\":").append(rs.getInt("id"))
                                  .append(",\"rollno\":").append(rs.getInt("rollno"))
                                  .append(",\"name\":\"").append(rs.getString("name")).append("\"")
                                  .append(",\"year\":").append(rs.getInt("year"))
                                  .append(",\"phone\":\"").append(rs.getString("phone_no")).append("\"")
                                  .append(",\"bookcount\":").append(rs.getInt("bookcount"))
                                  .append("}");
                        first = false;
                    }
                    jsonOutput.append("]");
                    out.print(jsonOutput.toString());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
