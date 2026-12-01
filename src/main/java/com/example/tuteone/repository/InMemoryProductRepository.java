package com.example.tuteone.repository;

import com.example.tuteone.DigitalProduct;
import com.example.tuteone.PhysicalProduct;
import com.example.tuteone.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        // Seed data moved here from ProductService. save() assigns the ids.
        save(new DigitalProduct(null, "Clean Code (E-Book)", 29.99, "downloads/clean-code.pdf", 4.2));
        save(new PhysicalProduct(null, "27-inch Monitor", 249.99, 5.4, "61cm x 41cm x 18cm"));
    }

    @Override
    public Product save(Product product) {
        // Assign the id BEFORE putting it in the map, or the key would be null.
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll() {
        // A copy, so callers cannot modify the storage by accident.
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}