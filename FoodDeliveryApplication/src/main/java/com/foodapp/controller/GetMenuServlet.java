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
import com.google.gson.Gson;

@WebServlet("/getMenu")
public class GetMenuServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();
    private Gson gson = new Gson();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        List<MenuItem> items = restaurantDAO.getMenuItemsByRestaurant(restaurantId);
        out.print(gson.toJson(items));
    }
}
