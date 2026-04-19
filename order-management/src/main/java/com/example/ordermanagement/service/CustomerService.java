package com.example.ordermanagement.service;

import com.example.ordermanagement.dto.CustomerRequest;
import com.example.ordermanagement.entity.Customer;
import com.example.ordermanagement.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer createCustomer(CustomerRequest request) {
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email sudah digunakan: " + request.getEmail());
        }
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setAddress(request.getAddress());
        return customerRepository.save(customer);
    }
    public Customer updateCustomer(Long id, CustomerRequest request) {
        return customerRepository.findById(id)
                .map(customer -> {
                    if (!customer.getEmail().equals(request.getEmail()) && 
                        customerRepository.existsByEmail(request.getEmail())) {
                        throw new RuntimeException("Email sudah digunakan: " + request.getEmail());
                    }
                    customer.setName(request.getName());
                    customer.setEmail(request.getEmail());
                    customer.setAddress(request.getAddress());
                    return customerRepository.save(customer);
                })
                .orElse(null);
    }
}
