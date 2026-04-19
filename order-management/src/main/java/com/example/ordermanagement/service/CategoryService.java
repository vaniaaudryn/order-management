package com.example.ordermanagement.service;

import com.example.ordermanagement.entity.Category;
import com.example.ordermanagement.entity.Product;
import com.example.ordermanagement.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    public List<Product> getProductsByCategoryId(Long id) {
        return categoryRepository.findById(id)
                .map(Category::getProducts)
                .orElseThrow(() -> new RuntimeException("Kategori tidak ditemukan"));
    }
}
