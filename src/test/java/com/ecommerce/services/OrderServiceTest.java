package com.ecommerce.services;

import com.ecommerce.models.Order;
import com.ecommerce.models.OrderItem;
import com.ecommerce.repositories.OrderRepository;
import com.ecommerce.repositories.OrderItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class OrderServiceTest {
    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    private Order testOrder;

    @BeforeEach
    public void setUp() {
        // Clear existing data
        orderItemRepository.deleteAll();
        orderRepository.deleteAll();
    }

    @Test
    public void testCreateOrder() {
        Long customerId = 1L;
        OrderItem item1 = new OrderItem(null, 100L, 2, new BigDecimal("10.00"));
        OrderItem item2 = new OrderItem(null, 101L, 1, new BigDecimal("20.00"));

        Order order = orderService.createOrder(customerId, Arrays.asList(item1, item2));

        assertNotNull(order.getId());
        assertEquals(customerId, order.getCustomerId());
        assertEquals("PENDING", order.getStatus());
        assertEquals(new BigDecimal("40.00"), order.getTotalAmount());
    }

    @Test
    public void testGetOrderById() {
        Long customerId = 1L;
        OrderItem item = new OrderItem(null, 100L, 1, new BigDecimal("10.00"));
        Order created = orderService.createOrder(customerId, Arrays.asList(item));

        Order retrieved = orderService.getOrderById(created.getId());

        assertNotNull(retrieved);
        assertEquals(created.getId(), retrieved.getId());
        assertEquals(customerId, retrieved.getCustomerId());
    }

    @Test
    public void testUpdateOrderStatus() {
        Long customerId = 1L;
        OrderItem item = new OrderItem(null, 100L, 1, new BigDecimal("10.00"));
        Order order = orderService.createOrder(customerId, Arrays.asList(item));

        boolean updated = orderService.updateOrderStatus(order.getId(), "PROCESSING");

        assertTrue(updated);
        Order updated_order = orderService.getOrderById(order.getId());
        assertEquals("PROCESSING", updated_order.getStatus());
    }

    @Test
    public void testCancelOrder() {
        Long customerId = 1L;
        OrderItem item = new OrderItem(null, 100L, 1, new BigDecimal("10.00"));
        Order order = orderService.createOrder(customerId, Arrays.asList(item));

        boolean cancelled = orderService.cancelOrder(order.getId());

        assertTrue(cancelled);
        Order cancelled_order = orderService.getOrderById(order.getId());
        assertEquals("CANCELLED", cancelled_order.getStatus());
    }

    @Test
    public void testGetCustomerOrders() {
        Long customerId = 1L;
        OrderItem item1 = new OrderItem(null, 100L, 1, new BigDecimal("10.00"));
        OrderItem item2 = new OrderItem(null, 101L, 2, new BigDecimal("15.00"));

        orderService.createOrder(customerId, Arrays.asList(item1));
        orderService.createOrder(customerId, Arrays.asList(item2));

        List<Order> orders = orderService.getCustomerOrders(customerId);

        assertEquals(2, orders.size());
        assertTrue(orders.stream().allMatch(o -> o.getCustomerId().equals(customerId)));
    }
}
