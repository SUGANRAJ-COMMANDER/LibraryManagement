package com;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/Login")
public class Login extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Login() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");


        User user = new User(username, password);
        HttpSession session = request.getSession();

        try {
            if (LoginDatabase.validateUser(user)) {
                session.setAttribute("username", username);
                session.setAttribute("rollno", LoginDatabase.getRo());
                session.setAttribute("year", LoginDatabase.getYe());
                response.sendRedirect("home.jsp"); // Redirect to home.jsp after successful login
            } else {
                response.sendRedirect("login.jsp"); // Redirect to login.jsp on failed login
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp"); // Redirect to an error page if an exception occurs
        }
    }
}




