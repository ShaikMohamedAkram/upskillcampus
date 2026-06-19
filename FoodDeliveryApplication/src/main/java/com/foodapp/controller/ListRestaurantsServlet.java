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
        
        out.println("<html><head><link rel='stylesheet' href='css/style.css'><title>Browse Restaurants - FoodieExpress</title></head><body>");
        out.println("<nav class='navbar'><a href='index.html' class='logo'>FoodieExpress</a><div class='nav-links'><a href='index.html'>Home</a></div></nav>");
        out.println("<div class='container'>");
        out.println("<h2>Nearby Restaurants</h2>");
        out.println("<div class='card-grid'>");
        
        if (restaurants.isEmpty()) {
            out.println("<p>No restaurants available at the moment.</p>");
        } else {
            for (Restaurant r : restaurants) {
                out.println("<div class='card'>");
                out.println("<h3>" + r.getName() + "</h3>");
                out.println("<p>" + r.getAddress() + "</p>");
                out.println("<a href='menu?restaurantId=" + r.getId() + "' class='btn'>View Menu</a>");
                out.println("</div>");
            }
        }
        out.println("</div><br><a href='index.html' class='btn btn-secondary'>Back to Home</a></div>");
        out.println("<footer>&copy; 2026 FoodieExpress</footer>");
        out.println("</body></html>");
    }
}
