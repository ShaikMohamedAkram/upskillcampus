package com.foodapp.controller;

import com.foodapp.dao.UserDAO;
import com.foodapp.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        User user = new User(username, password, email, role);
        
        if (userDAO.registerUser(user)) {
            if ("RESTAURANT".equalsIgnoreCase(role)) {
                response.sendRedirect("restaurantDashboard.html");
            } else {
                response.sendRedirect("index.html");
            }
        } else {
            response.getWriter().println("Registration failed. Username might already exist.");
        }
    }
}
