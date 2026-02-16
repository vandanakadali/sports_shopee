package com.ads.sportsshopee.repository;

import com.ads.sportsshopee.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("SELECT p FROM Product p WHERE p.category = :category")
    java.util.List<Product> findByCategory(@Param("category") String category);
}
