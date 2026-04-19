package com.example.ordermanagement.service;

import com.example.ordermanagement.entity.Customer;
import com.example.ordermanagement.entity.Order;
import com.example.ordermanagement.entity.OrderItem;
import com.example.ordermanagement.entity.Product;
import com.example.ordermanagement.repository.CustomerRepository;
import com.example.ordermanagement.repository.OrderRepository;
import com.example.ordermanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.ordermanagement.dto.OrderRequest;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public Order createOrder(OrderRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer tidak ditemukan"));
        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderNumber("ORD-" + System.currentTimeMillis());
        order.setStatus("PENDING");
        order.setOrderDate(request.getOrderDate());
        order.setCreatedAt(LocalDateTime.now());

        double total = 0.0;

        for (OrderRequest.ItemRequest req : request.getItems()) {
            Product product = productRepository.findById(req.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product tidak ditemukan"));

            if (product.getStock() < req.getQuantity()) {
                throw new RuntimeException("Stok produk tidak cukup: " + product.getName());
            }

            product.setStock(product.getStock() - req.getQuantity());
            productRepository.save(product);

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(req.getQuantity());
            item.setPrice(product.getPrice());
            item.setSubtotal(product.getPrice() * req.getQuantity());
            order.addItem(item);

            total += item.getSubtotal();
        }

        order.setTotalAmount(total);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public java.util.Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Transactional
    public Order cancelOrder(Long id) {
        return orderRepository.findById(id)
                .map(order -> {
                    if (order.getStatus().equals("CANCELLED")) {
                        throw new RuntimeException("Order sudah dibatalkan");
                    }
                    if (order.getStatus().equals("SHIPPED")) {
                        throw new RuntimeException("Order yang sudah dikirim tidak bisa dibatalkan");
                    }
                    
                    // Kembalikan stok
                    for (OrderItem item : order.getItems()) {
                        Product product = item.getProduct();
                        product.setStock(product.getStock() + item.getQuantity());
                        productRepository.save(product);
                    }
                    
                    order.setStatus("CANCELLED");
                    return orderRepository.save(order);
                })
                .orElseThrow(() -> new RuntimeException("Order tidak ditemukan"));
    }

    public Order updateStatus(Long orderId, String status) {
        return orderRepository.findById(orderId)
                .map(order -> {
                    if (status.equals("SHIPPED") && order.getStatus().equals("PENDING")) {
                        throw new RuntimeException("Order tidak boleh langsung ke SHIPPED jika status masih PENDING");
                    }
                    order.setStatus(status);
                    return orderRepository.save(order);
                })
                .orElse(null);
    }


}