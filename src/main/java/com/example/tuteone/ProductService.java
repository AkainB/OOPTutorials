package com.example.tuteone;

import com.example.tuteone.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    // The interface, never the implementation.
    private final ProductRepository repository;

    // Constructor injection: no @Autowired needed with a single constructor.
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        product.setId(null); // let the repository assign the id
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        getProductById(id);       // throws 404 if it is not there
        repository.delete(id);
    }

    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}