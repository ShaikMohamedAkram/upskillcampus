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
        
        out.println("<html><head><link rel='stylesheet' href='css/style.css'><script src='js/cart.js'></script></head><body>");
        out.println("<div class='container'><h2>Menu</h2><div class='card-grid'>");
        for (MenuItem item : items) {
            out.println("<div class='card'>");
            out.println("<h3>" + item.getName() + "</h3>");
            out.println("<p>" + item.getDescription() + "</p>");
            out.println("<p><strong>$" + item.getPrice() + "</strong></p>");
            out.println("<button onclick=\"addToCart({id:" + item.getId() + ", name:'" + item.getName() + "', price:" + item.getPrice() + ", restaurantId:" + restaurantId + ", description:'" + item.getDescription() + "'})\">Add to Cart</button>");
            out.println("</div>");
        }
        out.println("</div><br><a href='cart.html' class='btn'>View Cart 🛒</a> <a href='listRestaurants' class='btn btn-secondary'>Back to Restaurants</a></div>");
        out.println("<footer>&copy; 2026 FoodieExpress</footer>");
        out.println("<script src='https://cdn.jsdelivr.net/npm/alertifyjs@1.13.1/build/alertify.min.js'></script>");
        out.println("</body></html>");
    }
}
