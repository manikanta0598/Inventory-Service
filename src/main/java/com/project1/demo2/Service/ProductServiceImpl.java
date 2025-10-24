package com.project1.demo2.Service;

import com.project1.demo2.DTO.ProductRequest;
import com.project1.demo2.DTO.ProductResponse;
import com.project1.demo2.Model.Product;
import com.project1.demo2.Repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ModelMapper modelMapper;
    private final ProductRepository productRepository;


    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse getProductDetails(Long productId){
        Product product=productRepository.findById(productId).orElseThrow(()-> new IllegalArgumentException("Product id " +
                "not " +
                "found"));

        ProductResponse response= modelMapper.map(product,ProductResponse.class);
        return response;
    }

    @Override
    public ProductResponse addProduct(ProductRequest request) {
        Product product = new Product(request.getSKU(),request.getProductName(),request.getPrice(),
                request.getQuantity(),request.isStockAvailability());

        Product savedProduct=productRepository.save(product);

        ProductResponse savedResponse=modelMapper.map(savedProduct, ProductResponse.class);

        return savedResponse;

    }

    @Override
    public ProductResponse updateProduct(Long productId, ProductRequest request) {
        Product product=productRepository.findById(productId).orElseThrow(()->new IllegalArgumentException("User not " +
                "available with this id"));

        product.setProductName(request.getProductName());
        product.setQuantity(request.getQuantity());
        product.setStockAvailability(request.isStockAvailability());
        product.setPrice(request.getPrice());
        product.setSKU(request.getSKU());

        Product savedProduct=productRepository.save(product);

        ProductResponse updatedResponse=modelMapper.map(savedProduct, ProductResponse.class);

        return updatedResponse;

    }

    @Override
    public List<ProductResponse> getFilteredProducts(Boolean available, Double minPrice, Double maxPrice) {

        List<Product> products = productRepository.filteredProducts(available,minPrice,maxPrice);
        return products.stream().map(product -> modelMapper.map(product,ProductResponse.class)).toList();
    }

    @Override
    public List<ProductResponse> searchProduct(String search) {
        List<Product> products= productRepository.findByProductNameContainingIgnoreCase(search);
        return products.stream().map(product -> modelMapper.map(product,ProductResponse.class)).toList();
    }
}
