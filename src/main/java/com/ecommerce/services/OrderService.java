package com.ecommerce.services;

import com.ecommerce.models.Order;
import com.ecommerce.models.OrderItem;
import com.ecommerce.repositories.OrderRepository;
import com.ecommerce.repositories.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.*;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    /**
     * Create a new order with associated items
     * @param customerId The ID of the customer placing the order
     * @param items List of order items to add to the order
     * @return The created Order object
     */
    @Transactional
    public Order createOrder(Long customerId, List<OrderItem> items) {
        // Calculate total amount from items
        BigDecimal totalAmount = items.stream()
                .map(item -> item.getUnitPrice().multiply(new BigDecimal(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Create and save the order
        String orderNumber = "ORD-" + System.currentTimeMillis();
        Order order = new Order(orderNumber, customerId, totalAmount);
        Order savedOrder = orderRepository.save(order);

        // Save all order items
        for (OrderItem item : items) {
            item.setOrderId(savedOrder.getId());
            orderItemRepository.save(item);
        }

        return savedOrder;
    }

    /**
     * Retrieve an order by its ID
     * @param orderId The ID of the order to retrieve
     * @return The Order object, or null if not found
     */
    public Order getOrderById(Long orderId) {
        Optional<Order> order = orderRepository.findById(orderId);
        return order.orElse(null);
    }

    /**
     * Update the status of an order
     * @param orderId The ID of the order to update
     * @param status The new status (e.g., PENDING, PROCESSING, COMPLETED, CANCELLED)
     * @return true if successful, false otherwise
     */
    @Transactional
    public boolean updateOrderStatus(Long orderId, String status) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            order.setStatus(status);
            orderRepository.save(order);
            return true;
        }
        return false;
    }

    /**
     * Cancel an order by setting its status to CANCELLED
     * @param orderId The ID of the order to cancel
     * @return true if successful, false otherwise
     */
    @Transactional
    public boolean cancelOrder(Long orderId) {
        return updateOrderStatus(orderId, "CANCELLED");
    }

    /**
     * Retrieve all orders for a specific customer
     * @param customerId The ID of the customer
     * @return List of orders belonging to the customer
     */
    public List<Order> getCustomerOrders(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
