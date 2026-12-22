package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_records")
public class InventoryRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "product_id", unique = true, nullable = false)
    private Product product;

    private int quantityAvailable;
    private LocalDateTime lastUpdated;

    public InventoryRecord() {}

    public InventoryRecord(Product product, int quantityAvailable) {
        this.product = product;
        this.quantityAvailable = quantityAvailable;
        this.lastUpdated = LocalDateTime.now();
    }

    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { this.id = id; }

    public Product getProduct() { 
        return product; 
    }
    public void setProduct(Product product) { 
        this.product = product; 
    }

    public int getQuantityAvailable() { 
        return quantityAvailable; 
    }
    public void setQuantityAvailable(int quantityAvailable) { 
        this.quantityAvailable = quantityAvailable; 
    }

    public LocalDateTime getLastUpdated() { 
        return lastUpdated; 
    }
    public void setLastUpdated(LocalDateTime lastUpdated) { 
        this.lastUpdated = lastUpdated; 
    }
}
