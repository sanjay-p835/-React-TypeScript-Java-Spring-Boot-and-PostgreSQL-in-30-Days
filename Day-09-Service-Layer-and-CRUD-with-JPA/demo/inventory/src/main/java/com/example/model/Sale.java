package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sales")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private int quantitySold;
    private double totalAmount;
    private LocalDateTime saleDate;

    public Sale() {}

    public Sale(Product product, int quantitySold, double totalAmount) {
        this.product = product;
        this.quantitySold = quantitySold;
        this.totalAmount = totalAmount;
        this.saleDate = LocalDateTime.now();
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

    public int getQuantitySold() { 
        return quantitySold; 
    }
    public void setQuantitySold(int quantitySold) { 
        this.quantitySold = quantitySold; 
    }

    public double getTotalAmount() { 
        return totalAmount; 
    }
    public void setTotalAmount(double totalAmount) { 
        this.totalAmount = totalAmount; 
    }

    public LocalDateTime getSaleDate() { 
        return saleDate; 
    }
    public void setSaleDate(LocalDateTime saleDate) { 
        this.saleDate = saleDate; 
    }
}
