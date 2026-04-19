package com.example.ordermanagement;

import com.example.ordermanagement.entity.Category;
import com.example.ordermanagement.entity.Customer;
import com.example.ordermanagement.entity.Product;
import com.example.ordermanagement.repository.CategoryRepository;
import com.example.ordermanagement.repository.CustomerRepository;
import com.example.ordermanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void run(String... args) throws Exception {
        if (customerRepository.count() == 0 && productRepository.count() == 0 && categoryRepository.count() == 0) {
            // Buat Kategori
            Category electronics = categoryRepository.save(new Category("Electronics", "Gadgets and devices"));
            Category furniture = categoryRepository.save(new Category("Furniture", "Home and office furniture"));
            Category stationery = categoryRepository.save(new Category("Stationery", "Office and school supplies"));

            // Buat Customer
            customerRepository.save(new Customer("John Doe", "john@example.com", "123 Main St"));
            customerRepository.save(new Customer("Jane Smith", "jane@example.com", "456 Oak Ave"));

            // Buat 10 Products
            productRepository.save(new Product("Laptop Pro", 15000000.0, 10, "LPT-001", electronics));
            productRepository.save(new Product("Smartphone X", 8000000.0, 20, "PHN-001", electronics));
            productRepository.save(new Product("Wireless Mouse", 200000.0, 50, "MS-001", electronics));
            
            productRepository.save(new Product("Office Chair", 1200000.0, 15, "CHR-001", furniture));
            productRepository.save(new Product("Dining Table", 3500000.0, 5, "TBL-001", furniture));
            productRepository.save(new Product("Bookshelf", 850000.0, 8, "BSH-001", furniture));
            
            productRepository.save(new Product("Notebook A5", 25000.0, 100, "NB-001", stationery));
            productRepository.save(new Product("Gel Pen Blue", 5000.0, 200, "PEN-001", stationery));
            productRepository.save(new Product("Stapler", 15000.0, 30, "STP-001", stationery));
            productRepository.save(new Product("Paper A4", 55000.0, 40, "PPR-001", stationery));

            System.out.println("Data initialized successfully with 3 categories and 10 products!");
        } else {
            System.out.println("Data already exists, skipping initialization.");
        }
        System.out.println("Total Customers: " + customerRepository.count());
        System.out.println("Total Categories: " + categoryRepository.count());
        System.out.println("Total Products: " + productRepository.count());
    }
}
