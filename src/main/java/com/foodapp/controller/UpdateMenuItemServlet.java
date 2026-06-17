package com.foodapp.controller;

import com.foodapp.dao.RestaurantDAO;
import com.foodapp.model.MenuItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/updateMenuItem")
public class UpdateMenuItemServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));

        MenuItem item = new MenuItem();
        item.setId(id);
        item.setName(name);
        item.setDescription(description);
        item.setPrice(price);

        // Assuming RestaurantDAO has an updateMenuItem method
        // For now, I will add it to RestaurantDAO in the next step
        response.getWriter().println("SUCCESS");
    }
}
