package com.example.tuteone;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class ProductController {

    private final ProductService productservice;

    // Constructor injection: one constructor, so Spring uses it automatically.
    public ProductController(ProductService productservice) {
        this.productservice = productservice;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productservice.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productservice.getProductById(id); // 404 via GlobalExceptionHandler if missing
    }

    // TEMPORARY (Tutorial 5): accepts a concrete subclass so Jackson can build it from JSON.
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productservice.addProduct(product);
    }

    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productservice.getAllSummaries();
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productservice.deleteProduct(id);
    }

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productservice.findByName(name);
    }
}