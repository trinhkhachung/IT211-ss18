package com.re.session18.service;


import com.re.session18.model.dto.request.OrderRequestDTO;
import com.re.session18.model.entity.Order;
import java.util.List;

public interface OrderService {
    Order createOrder(OrderRequestDTO orderRequest, String currentUserEmail);
    List<Order> getMyOrderHistory(String currentUserEmail);
    List<Order> getAllOrders();
    Order updateOrderStatus(Long orderId, String status);
}
