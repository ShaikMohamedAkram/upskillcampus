package com.foodapp.controller;

import com.foodapp.dao.OrderDAO;
import com.foodapp.dao.DriverDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/acceptOrder")
public class AcceptOrderServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();
    private DriverDAO driverDAO = new DriverDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int orderId = Integer.parseInt(request.getParameter("orderId"));
        String action = request.getParameter("action");
        int driverId = request.getParameter("driverId") != null ? Integer.parseInt(request.getParameter("driverId")) : -1;

        if ("ACCEPT".equals(action)) {
            orderDAO.updateOrderStatus(orderId, "PREPARING");
            response.getWriter().println("Order accepted and is now being prepared.");
        } else if ("ASSIGN".equals(action)) {
            if (orderDAO.assignDriver(orderId, driverId)) {
                driverDAO.updateDriverStatus(driverId, "BUSY");
                response.getWriter().println("Driver assigned successfully!");
            } else {
                response.getWriter().println("Failed to assign driver.");
            }
        }
    }
}
