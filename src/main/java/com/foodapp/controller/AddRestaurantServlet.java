package com.foodapp.controller;

import com.foodapp.dao.RestaurantDAO;
import com.foodapp.model.Restaurant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addRestaurant")
public class AddRestaurantServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        int ownerId = Integer.parseInt(request.getParameter("ownerId"));

        Restaurant restaurant = new Restaurant(name, address, ownerId);
        restaurantDAO.addRestaurant(restaurant);
        
        response.getWriter().println("Restaurant added successfully.");
    }
}
