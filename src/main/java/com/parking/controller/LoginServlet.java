package com.parking.controller;

import com.parking.model.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String query = "SELECT * FROM users WHERE email = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Login success - create session
                HttpSession session = request.getSession();
                session.setAttribute("userId", rs.getInt("user_id"));
                session.setAttribute("userName", rs.getString("name"));
                session.setAttribute("vehicleType", rs.getString("vehicle_type"));

                response.sendRedirect("DashboardServlet");
//                if (rs.next()) {
//                    User user = new User(
//                            rs.getInt("user_id"),
//                            rs.getString("name"),
//                            rs.getString("email"),
//                            rs.getString("vehicle_type")
//                    );
//
//                    HttpSession session = request.getSession();
//                    session.setAttribute("loggedUser", user);
            //}// storing user directly
                    response.sendRedirect("DashboardServlet");

            } else {
                // Login failed+++++++++++++++++++++++

                response.sendRedirect("index.jsp?error=1");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp?error=1");
        }
    }
}