package com.foodapp.controller;

import com.foodapp.dao.RestaurantDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deleteMenuItem")
public class DeleteMenuItemServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        if (restaurantDAO.deleteMenuItem(id)) {
            response.getWriter().println("SUCCESS");
        } else {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().println("FAILURE");
        }
    }
}
