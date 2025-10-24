package com.project1.demo2.DTO;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class ProductResponse {

    private int SKU;
    private String productName;
    private Double price;
    private int quantity;
    private Boolean stockAvailability;

    public ProductResponse(int SKU, String productName, Double price, int quantity, Boolean stockAvailability) {
        this.SKU = SKU;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.stockAvailability = stockAvailability;
    }

    public ProductResponse() {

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
