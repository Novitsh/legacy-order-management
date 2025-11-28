package com.ecommerce.services;

import com.ecommerce.models.Customer;
import com.ecommerce.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.transaction.Transactional;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    /**
     * Register a new customer
     * @param name The customer's full name
     * @param email The customer's email address
     * @param phone The customer's phone number
     * @param address The customer's physical address
     * @return The created Customer object
     */
    @Transactional
    public Customer registerCustomer(String name, String email, String phone, String address) {
        // Check if email already exists
        Optional<Customer> existing = customerRepository.findByEmail(email);
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Customer with email " + email + " already exists");
        }

        Customer customer = new Customer(name, email, phone, address);
        return customerRepository.save(customer);
    }

    /**
     * Retrieve a customer by their ID
     * @param customerId The ID of the customer
     * @return The Customer object, or null if not found
     */
    public Customer getCustomerById(Long customerId) {
        Optional<Customer> customer = customerRepository.findById(customerId);
        return customer.orElse(null);
    }

    /**
     * Update customer information
     * @param customerId The ID of the customer to update
     * @param name The new name (can be null to keep existing)
     * @param phone The new phone number (can be null to keep existing)
     * @param address The new address (can be null to keep existing)
     * @return true if successful, false otherwise
     */
    @Transactional
    public boolean updateCustomerInfo(Long customerId, String name, String phone, String address) {
        Optional<Customer> customerOpt = customerRepository.findById(customerId);
        if (customerOpt.isPresent()) {
            Customer customer = customerOpt.get();
            if (name != null && !name.isEmpty()) {
                customer.setName(name);
            }
            if (phone != null && !phone.isEmpty()) {
                customer.setPhone(phone);
            }
            if (address != null && !address.isEmpty()) {
                customer.setAddress(address);
            }
            customerRepository.save(customer);
            return true;
        }
        return false;
    }

    /**
     * Find a customer by email address
     * @param email The email address to search for
     * @return The Customer object, or null if not found
     */
    public Customer findByEmail(String email) {
        Optional<Customer> customer = customerRepository.findByEmail(email);
        return customer.orElse(null);
    }
}
