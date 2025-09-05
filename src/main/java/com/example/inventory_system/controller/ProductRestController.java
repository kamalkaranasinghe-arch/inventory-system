package com.example.inventory_system.controller;



import com.example.inventory_system.model.product;
import com.example.inventory_system.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products") // base URL for JSON endpoints
public class ProductRestController {

    private final ProductService service;

    public ProductRestController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<product> all() {
        return service.listAll();
    }

    @GetMapping("/{id}")
    public product one(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public product create(@RequestBody product product) {
        return service.save(product);
    }

    @PutMapping("/{id}")
    public product update(@PathVariable Long id, @RequestBody product updated) {
        // ensure correct id
        updated.setId(id);
        return service.save(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

