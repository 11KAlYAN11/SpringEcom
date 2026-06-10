package com.example.ecom.controller;

import com.example.ecom.model.Product;
import com.example.ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// If you used the Controller annotation, you would need to add @ResponseBody to each method to indicate that the return value should be serialized and sent as the response body. By using @RestController, you can omit the @ResponseBody annotation on each method, as it is implied for all methods in the class.
@RequestMapping("/api")
public class ProductController {
    // This is a placeholder for the ProductController. You can add methods to handle CRUD operations for products here.

    @Autowired // here we are using the filed level injection, we can also use constructor or setter injection. But constructor injection is recommended as it makes the code more testable and easier to understand.
    ProductService service;


    @GetMapping("/products")

    // This ResponseEntity is a wrapper around the actual response body and allows us to set the status code and headers of the response. It is a generic class that takes the type of the response body as a parameter. In this case, we are returning a list of products, so we use ResponseEntity<List<Product>> as the return type of the method.
    public ResponseEntity<List<Product>> getProducts() {
        // return "Hello From ProductController!";
        // return ResponseEntity.ok(service.getProducts());
        return new ResponseEntity<>(service.getProducts(), HttpStatus.OK); // Both are same
    }

    @GetMapping("products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = service.getProductById(id);
        if(product == null) {
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(product, HttpStatus.OK);
        // return new ResponseEntity<>(service.getProductById(id), HttpStatus.OK); // Both are same
    }

    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(Product product) {
        return new ResponseEntity<>(service.addProduct(product), HttpStatus.CREATED);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable int id,
            @RequestBody Product product) {

        Product updated = service.updateProduct(id, product);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }


}
