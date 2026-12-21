package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "purchases")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private int quantityPurchased;
    private double unitCost;
    private LocalDateTime purchaseDate;

    public Purchase() {}

    public Purchase(Product product, int quantityPurchased, double unitCost) {
        this.product = product;
        this.quantityPurchased = quantityPurchased;
        this.unitCost = unitCost;
        this.purchaseDate = LocalDateTime.now();
    }

    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }

    public Product getProduct() { 
        return product; 
    }
    public void setProduct(Product product) { 
        this.product = product; 
    }

    public int getQuantityPurchased() { 
        return quantityPurchased; 
    }
    public void setQuantityPurchased(int quantityPurchased) { 
        this.quantityPurchased = quantityPurchased; 
    }

    public double getUnitCost() { 
        return unitCost; 
    }
    public void setUnitCost(double unitCost) { 
        this.unitCost = unitCost; 
    }

    public LocalDateTime getPurchaseDate() {
        return purchaseDate; 
    }
    public void setPurchaseDate(LocalDateTime purchaseDate) { 
        this.purchaseDate = purchaseDate; 
    }

}
