package com.foodapp.controller;

import com.foodapp.dao.RestaurantDAO;
import com.foodapp.model.MenuItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/menu")
public class ListMenuServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        List<MenuItem> items = restaurantDAO.getMenuItemsByRestaurant(restaurantId);
        
        out.println("<html><body><h2>Menu</h2><ul>");
        for (MenuItem item : items) {
            out.println("<li>" + item.getName() + ": $" + item.getPrice() + 
                        " (" + item.getDescription() + ")</li>");
        }
        out.println("</ul><a href='listRestaurants'>Back to Restaurants</a></body></html>");
    }
}
