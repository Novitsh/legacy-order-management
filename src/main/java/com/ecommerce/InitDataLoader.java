package com.ecommerce;

import com.ecommerce.models.Customer;
import com.ecommerce.models.OrderItem;
import com.ecommerce.services.CustomerService;
import com.ecommerce.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class InitDataLoader implements CommandLineRunner {
    @Autowired
    private CustomerService customerService;

    @Autowired
    private OrderService orderService;

    @Override
    public void run(String... args) throws Exception {
        // Create sample customers
        Customer customer1 = customerService.registerCustomer(
                "John Doe",
                "john.doe@example.com",
                "+1-555-0100",
                "123 Main St, Springfield, IL 62701"
        );

        Customer customer2 = customerService.registerCustomer(
                "Jane Smith",
                "jane.smith@example.com",
                "+1-555-0101",
                "456 Oak Ave, Springfield, IL 62702"
        );

        // Create sample orders
        OrderItem item1 = new OrderItem(null, 1001L, 2, new BigDecimal("29.99"));
        OrderItem item2 = new OrderItem(null, 1002L, 1, new BigDecimal("49.99"));

        orderService.createOrder(customer1.getId(), Arrays.asList(item1, item2));

        OrderItem item3 = new OrderItem(null, 1003L, 3, new BigDecimal("19.99"));
        orderService.createOrder(customer2.getId(), Arrays.asList(item3));

        System.out.println("Sample data loaded successfully!");
    }
}
