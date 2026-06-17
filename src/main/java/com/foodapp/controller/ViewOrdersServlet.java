package com.foodapp.controller;

import com.foodapp.dao.OrderDAO;
import com.foodapp.model.Order;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/viewOrders")
public class ViewOrdersServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        List<Order> orders = orderDAO.getOrdersByRestaurant(restaurantId);
        
        out.println("<html><head><link rel='stylesheet' href='css/style.css'></head><body>");
        out.println("<div class='container'><h2>Incoming Orders</h2><div class='card-grid'>");
        
        if (orders.isEmpty()) {
            out.println("<p>No orders yet.</p>");
        } else {
            for (Order o : orders) {
                out.println("<div class='card'>");
                out.println("<h3>Order #" + o.getId() + "</h3>");
                out.println("<p>Total: $" + o.getTotalAmount() + "</p>");
                out.println("<p>Status: <strong>" + o.getStatus() + "</strong></p>");
                out.println("<form action='acceptOrder' method='POST'>");
                out.println("<input type='hidden' name='orderId' value='" + o.getId() + "'>");
                out.println("<input type='hidden' name='action' value='ACCEPT'>");
                out.println("<button type='submit'>Accept Order</button>");
                out.println("</form>");
                out.println("<form action='acceptOrder' method='POST' style='margin-top: 10px;'>");
                out.println("<input type='hidden' name='orderId' value='" + o.getId() + "'>");
                out.println("<input type='hidden' name=" + "'action' " + "value='ASSIGN'>");
                out.println("<input type='number' name='driverId' placeholder='Driver ID' required>");
                out.println("<button type='submit'>Assign Driver</button>");
                out.println("</form>");
                out.println("</div>");
            }
        }
        out.println("</div><br><a href='restaurantDashboard.html' class='btn btn-secondary'>Back to Dashboard</a></div></body></html>");
    }
}
