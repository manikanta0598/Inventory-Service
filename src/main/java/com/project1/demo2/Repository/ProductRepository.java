package com.project1.demo2.Repository;

import com.project1.demo2.DTO.ProductResponse;
import com.project1.demo2.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {

    @Query("SELECT p FROM Product p WHERE "+
            "(:available IS NULL OR p.stockAvailability=:available) AND "+
            "(:minPrice IS NULL OR p.price>=:minPrice) AND "+
            "(:maxPrice IS NULL OR p.price<=:maxPrice)")

    List<Product> filteredProducts(@Param("available") Boolean available,
                                              @Param("minPrice") Double minPrice,
                                              @Param("maxPrice") Double maxPrice);

    List<Product> findByProductNameContainingIgnoreCase(String search);
}
