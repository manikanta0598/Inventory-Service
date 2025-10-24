package com.project1.demo2.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(nullable = false, unique = true)
    private int SKU;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private Boolean stockAvailability;

    public Product( int SKU, String productName, Double price, int quantity, Boolean stockAvailability) {

        this.SKU = SKU;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.stockAvailability = stockAvailability;
    }

    public Product() {
    }

    public int getSKU() {
        return SKU;
    }

    public void setSKU(int SKU) {
        this.SKU = SKU;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isStockAvailability() {
        return stockAvailability;
    }

    public void setStockAvailability(Boolean stockAvailability) {
        this.stockAvailability = stockAvailability;
    }
}
