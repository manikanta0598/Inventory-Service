package com.project1.demo2.Service;

import com.project1.demo2.DTO.ProductRequest;
import com.project1.demo2.DTO.ProductResponse;
import com.project1.demo2.Model.Product;

import java.util.List;

public interface ProductService {
    ProductResponse getProductDetails(Long productId);

    ProductResponse addProduct(ProductRequest request);

    ProductResponse updateProduct(Long productId, ProductRequest request);

    List<ProductResponse> getFilteredProducts(Boolean available, Double minPrice, Double maxPrice);

    List<ProductResponse> searchProduct(String search);
}
