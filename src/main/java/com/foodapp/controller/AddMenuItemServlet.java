package com.foodapp.controller;

import com.foodapp.dao.RestaurantDAO;
import com.foodapp.model.MenuItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addMenuItem")
public class AddMenuItemServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));

        MenuItem item = new MenuItem(restaurantId, name, description, price);
        restaurantDAO.addMenuItem(item);
        
        response.getWriter().println("Menu item added successfully.");
    }
}
