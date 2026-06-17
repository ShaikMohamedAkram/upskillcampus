package com.foodapp.controller;

import com.foodapp.dao.OrderDAO;
import com.foodapp.model.Order;
import com.foodapp.model.OrderItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        
        if (userId == null) {
            response.sendRedirect("login.html");
            return;
        }

        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        double totalAmount = Double.parseDouble(request.getParameter("totalAmount"));
        String cartJson = request.getParameter("cartItems");

        Order order = new Order(userId, restaurantId, totalAmount, "PLACED");
        List<OrderItem> items = new ArrayList<>();
        
        try {
            JSONArray jsonArray = new JSONArray(cartJson);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                items.add(new OrderItem(0, obj.getInt("id"), obj.getInt("quantity"), obj.getDouble("price")));
            }
        } catch (Exception e) {
            response.getWriter().println("Invalid cart data.");
            return;
        }
        
        int orderId = orderDAO.placeOrder(order, items);
        
        if (orderId != -1) {
            response.getWriter().println("<html><body><script src='https://cdn.jsdelivr.net/npm/alertifyjs@1.13.1/build/alertify.min.js'></script>" +
                "<script>alertify.success('Order Placed Successfully! Order ID: " + orderId + "');" +
                "setTimeout(() => { window.location.href='trackOrder.html?orderId=" + orderId + "'; }, 3000);</script></body></html>");
        } else {
            response.getWriter().println("Order placement failed.");
        }
    }
}
