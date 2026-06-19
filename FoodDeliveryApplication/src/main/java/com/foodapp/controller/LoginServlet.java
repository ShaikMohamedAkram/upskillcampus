package com.foodapp.controller;

import com.foodapp.dao.UserDAO;
import com.foodapp.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            java.sql.Connection conn = com.foodapp.dao.DBConnection.getConnection();
            String query = "SELECT id, username, password, role FROM users WHERE username = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hashedPw = rs.getString("password");
                if (BCrypt.checkpw(password, hashedPw)) {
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
                    sendErrorResponse(response);
                }
            } else {
                sendErrorResponse(response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500);
        }
    }

    private void sendErrorResponse(HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        response.getWriter().println("<script src='https://cdn.jsdelivr.net/npm/alertifyjs@1.13.1/build/alertify.min.js'></script>" +
            "<script>alertify.error('Invalid username or password!'); setTimeout(() => { window.location.href='login.html'; }, 2000);</script>");
    }
}
