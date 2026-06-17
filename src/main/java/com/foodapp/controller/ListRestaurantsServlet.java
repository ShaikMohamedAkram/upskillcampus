package com.foodapp.controller;

import com.foodapp.dao.RestaurantDAO;
import com.foodapp.model.Restaurant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/listRestaurants")
public class ListRestaurantsServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        List<Restaurant> restaurants = restaurantDAO.getAllRestaurants();
        
        out.println("<html><body><h2>Nearby Restaurants</h2><ul>");
        for (Restaurant r : restaurants) {
            out.println("<li>" + r.getName() + " - " + r.getAddress() + 
                        " <a href='menu?restaurantId=" + r.getId() + "'>View Menu</a></li>");
        }
        out.println("</ul><a href='index.html'>Back to Home</a></body></html>");
    }
}
