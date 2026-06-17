package com.foodapp.controller;

import com.foodapp.dao.UserDAO;
import com.foodapp.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Simple auth logic for prototype
        try {
            java.sql.Connection conn = com.foodapp.dao.DBConnection.getConnection();
            String query = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                HttpSession session = request.getSession();
                session.setAttribute("userId", rs.getInt("id"));
                session.setAttribute("username", rs.getString("username"));
                String role = rs.getString("role");

                if ("RESTAURANT".equalsIgnoreCase(role)) {
                    response.sendRedirect("restaurantDashboard.html");
                } else {
                    response.sendRedirect("listRestaurants");
                }
            } else {
                response.getWriter().println("<script src='https://cdn.jsdelivr.net/npm/alertifyjs@1.13.1/build/alertify.min.js'></script>" +
                    "<script>alertify.error('Invalid username or password!'); setTimeout(() => { window.location.href='login.html'; }, 2000);</script>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500);
        }
    }
}
