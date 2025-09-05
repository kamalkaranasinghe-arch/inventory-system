package com.example.inventory_system.model;



import jakarta.persistence.*;

// @Entity -> tells JPA that this class maps to a DB table named "product" (default)
@Entity
public class product {

    // @Id -> primary key; @GeneratedValue -> auto-increment by DB
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // simple columns (name, category, price, quantity)
    private String name;
    private String category;

    // double for price, int for quantity
    private double price;
    private int quantity;

    // --- getters & setters (needed by JPA & Spring) ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
