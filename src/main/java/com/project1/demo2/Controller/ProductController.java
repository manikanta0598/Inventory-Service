package com.project1.demo2.Controller;

import com.project1.demo2.DTO.ProductRequest;
import com.project1.demo2.DTO.ProductResponse;
import com.project1.demo2.Service.ProductService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ModelMapper modelMapper;

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProductDetails(@PathVariable Long productId){
        ProductResponse response=productService.getProductDetails(productId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/filter")
    public List<ProductResponse> getFilteredProducts(@RequestParam(required = false) Boolean available,
                                                     @RequestParam(required = false) Double minPrice,
                                                     @RequestParam(required = false) Double maxPrice){
        return productService.getFilteredProducts(available,minPrice, maxPrice);
    }

    @GetMapping("/search/{search}")
    public List<ProductResponse> searchProduct(@PathVariable String search){
        return productService.searchProduct(search);
    }

    @PostMapping("/register")
    public ResponseEntity<ProductResponse> addProduct(@RequestBody ProductRequest request){
        ProductResponse response=productService.addProduct(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long productId, @RequestBody ProductRequest request){
        ProductResponse response=productService.updateProduct(productId,request);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
}
