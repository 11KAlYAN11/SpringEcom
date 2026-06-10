package com.example.ecom.service;

import com.example.ecom.model.Product;
import com.example.ecom.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    // This is main service all the business logic will be here. It will interact with the repository to perform CRUD operations on the Product entity. You can add methods like createProduct, getProductById, updateProduct, deleteProduct, etc. here.
    @Autowired
    ProductRepository repo;

    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(new Product());
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public Product updateProduct(int id, Product product) {
        Product existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        product.setId(id); // Here the setId is important because if we don't set the id, then it will create a new product instead of updating the existing one. So we need to set the id of the product to be updated to the id of the existing product.
        return repo.save(product);

    }
    public void deleteProduct(int id) {
        repo.deleteById(id);
    }


}
