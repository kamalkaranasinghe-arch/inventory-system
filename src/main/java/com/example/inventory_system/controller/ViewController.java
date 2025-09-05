package com.example.inventory_system.controller;



import com.example.inventory_system.model.product;
import com.example.inventory_system.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ViewController {

    private final ProductService service;

    public ViewController(ProductService service) {
        this.service = service;
    }

    // Home page → show products table
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("listProducts", service.listAll());
        return "index";  // renders templates/index.html
    }

    // Show form to create a product
    @GetMapping("/products/new")
    public String createForm(Model model) {
        model.addAttribute("product", new product());
        return "new_product"; // templates/new_product.html
    }

    // Save the form (create or update)
    @PostMapping("/products/save")
    public String save(@ModelAttribute("product") product p) {
        service.save(p);
        return "redirect:/";
    }

    // Show edit form
    @GetMapping("/products/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", service.get(id));
        return "update_product"; // templates/update_product.html
    }

    // Delete and reload
    @GetMapping("/products/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
