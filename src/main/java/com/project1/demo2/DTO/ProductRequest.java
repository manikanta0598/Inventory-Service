package com.project1.demo2.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductRequest {

    @NotBlank(message = "Valid bar-code")
    private int SKU;

    @NotBlank(message = "Valid product name")
    private String productName;

    private Double price;

    private int quantity;

    private Boolean stockAvailability;

    public ProductRequest(int SKU, String productName, Double price, int quantity, Boolean stockAvailability) {
        this.SKU = SKU;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.stockAvailability = stockAvailability;
    }

    public @NotBlank(message = "Valid bar-code") int getSKU() {
        return SKU;
    }

    public void setSKU(@NotBlank(message = "Valid bar-code") int SKU) {
        this.SKU = SKU;
    }

    public @NotBlank(message = "Valid product name") String getProductName() {
        return productName;
    }

    public void setProductName(@NotBlank(message = "Valid product name") String productName) {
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
