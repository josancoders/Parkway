package com.example.parking_system.service;

import org.springframework.stereotype.Service;
import com.example.parking_system.repository.CustomerRepository;
import com.example.parking_system.entity.Customer;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
